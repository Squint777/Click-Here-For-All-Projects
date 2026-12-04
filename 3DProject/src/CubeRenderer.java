import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Path2D;

public class CubeRenderer extends JPanel implements MouseMotionListener {
    static final int WIDTH = 1000;
    static final int HEIGHT = 1000;
    static final double CUBE_DISTANCE = 10;
    static final double FOV_ANGLE = 45;
    static final int LINE_WIDTH = 3;

    double mouseX = 0;
    double mouseY = 0;

    Point3D[][] FACES = {
        // Bottom
        {
            new Point3D(-0.5, 0.5, -0.5),
            new Point3D(0.5, 0.5, -0.5),
            new Point3D(0.5, 0.5, 0.5),
            new Point3D(-0.5, 0.5, 0.5),
        },
        // Top
        {
            new Point3D(-0.5, -0.5, -0.5),
            new Point3D(0.5, -0.5, -0.5),
            new Point3D(0.5, -0.5, 0.5),
            new Point3D(-0.5, -0.5, 0.5),
        },
        // Front
        {
            new Point3D(-0.5, -0.5, 0.5),
            new Point3D(0.5, -0.5, 0.5),
            new Point3D(0.5, 0.5, 0.5),
            new Point3D(-0.5, 0.5, 0.5),
        },
        // Back
        {
            new Point3D(-0.5, -0.5, -0.5),
            new Point3D(0.5, -0.5, -0.5),
            new Point3D(0.5, 0.5, -0.5),
            new Point3D(-0.5, 0.5, -0.5),
        },
    };

    public CubeRenderer() {
        addMouseMotionListener(this);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        var g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(LINE_WIDTH));
        g2.setColor(Color.WHITE);

        double rx = (mouseX / WIDTH) * Math.PI;
        double ry = (mouseY / HEIGHT) * Math.PI;

        for (Point3D[] face : FACES) {
            Path2D path = new Path2D.Double();
            boolean first = true;

            for (Point3D p : face) {
                Point3D rotated = rotate3D(p, ry, rx, 0);
                double z = rotated.z + CUBE_DISTANCE;
                double x2d = transform2DTo3D(rotated.x, z);
                double y2d = transform2DTo3D(rotated.y, z);

                int screenX = (int) (x2d * WIDTH + WIDTH / 2);
                int screenY = (int) (y2d * HEIGHT + HEIGHT / 2);

                if (first) {
                    path.moveTo(screenX, screenY);
                    first = false;
                } else {
                    path.lineTo(screenX, screenY);
                }
            }

            path.closePath();
            g2.draw(path);
        }
    }

    double transform2DTo3D(double xy, double z) {
        double angleRadians = Math.toRadians(FOV_ANGLE);
        return xy / (z * Math.tan(angleRadians / 2));
    }

    Point3D rotate3D(Point3D p, double roll, double pitch, double yaw) {
        double cx = Math.cos(yaw), sx = Math.sin(yaw);
        double cy = Math.cos(pitch), sy = Math.sin(pitch);
        double cz = Math.cos(roll), sz = Math.sin(roll);

        double x = p.x, y = p.y, z = p.z;

        double newX = cx * cy * x +
                      (cx * sy * sz - sx * cz) * y +
                      (cx * sy * cz + sx * sz) * z;

        double newY = sx * cy * x +
                      (sx * sy * sz + cx * cz) * y +
                      (sx * sy * cz - cx * sz) * z;

        double newZ = -sy * x +
                      cy * sz * y +
                      cy * cz * z;

        return new Point3D(newX, newY, newZ);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("3D Cube Perspective");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new CubeRenderer());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static class Point3D {
        double x, y, z;

        Point3D(double x, double y, double z) {
            this.x = x; this.y = y; this.z = z;
        }
    }
}

