from fpdf import FPDF


name = input("name: ")
pdf = FPDF(orientation="P", unit="mm", format="A4")
pdf.add_page()
pdf.set_font("helvetica", "B", 50)
pdf.cell(0, 45, "CS50 Shirtificate", align="C")
pdf.image("shirtificate.png", 15, 80, 180, 190)
pdf.set_font_size(25)
pdf.set_text_color(255, 255, 255)
pdf.text(x=55, y=150, text=f"{name} took CS50")
pdf.output("shirtificate.pdf")
