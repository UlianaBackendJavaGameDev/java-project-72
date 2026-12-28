@import gg.jte.Content
@param String title
@param Content content
@param String flash
<!DOCTYPE html>
<html>
<head>
    <link href="/css/main.css" rel="stylesheet">
    <meta charset="UTF-8">
    <title>${title}</title>
</head>

<body>
    <nav></nav>
    <main>
        @if(flash != null && !flash.isEmpty())
            <div class="alert alert-success" role="alert">
                ${flash}
            </div>
        @endif
        ${content}
    </main>
</body>
</html>