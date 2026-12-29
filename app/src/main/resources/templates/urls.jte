@import java.util.List
@import hexlet.code.model.Url
@param List<Url> urls
@template.layout(title = "Список URL", flash = null,  content = @`
    <h1 class="text-3xl font-bold mb-4">Список URL</h1>
    <table data-test="urls" class="min-w-full border">
        <thead>
            <tr>
                <th>ID</th>
                <th>Имя</th>
                <th>Дата создания</th>
            </tr>
        </thead>
        <tbody>
            @for (Url url : urls)
                <tr>
                    <td>${url.getId()}</td>
                    <td><a href="/urls/${url.getId()}">${url.getName()}</a></td>
                    <td>${url.getCreatedAt().toString()}</td>
                </tr>
            @endfor
        </tbody>
    </table>
`)