@import hexlet.code.model.Url
@param Url url
@template.layout(title = "Страница", content = @`
    <table data-test="url">
        <tbody>
            <tr>
                <td>ID</td>
                <td>${url.getId()}</td>
            </tr>
            <tr>
                <td>Имя</td>
                <td>${url.getName()}</td>
            </tr>
            <tr>
                <td>Дата создания</td>
                <td>${url.getCreatedAt()}</td>
            </tr>
        </tbody>
    </table>
`)