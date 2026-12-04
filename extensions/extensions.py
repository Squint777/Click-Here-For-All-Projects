n = str(input('file name: ')).strip()
i = str(n[-3:]).lower()
p = str(n[-4:]).lower()
if i=='pdf' or i=='jpg' or i=='gif' or i=='png' or i=='txt' or i=='zip':
    match i:
        case 'pdf':
            print('application/pdf')
        case 'jpg':
            print('image/jpeg')
        case 'gif':
            print('image/gif')
        case 'png':
            print('image/png')
        case 'txt':
            print('text/plain')
        case 'zip':
            print('application/zip')
elif p=='jpeg':
    print('image/jpeg')
else:
    print('application/octet-stream')
