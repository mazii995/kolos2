private String buildHtmlPage() {
    StringBuilder html = new StringBuilder();

    html.append("<!DOCTYPE html>");
    html.append("<html>");
    html.append("<head>");
    html.append("<meta charset=\"UTF-8\">");
    html.append("</head>");
    html.append("<body>");

    html.append("<table border=\"1\">");
    html.append("<tr>");
    html.append("<th>ID</th><th>Nazwa</th><th>Cena</th><th>Ilość</th>");
    html.append("</tr>");

    html.append("<tr>");
    html.append("<td>1</td><td>monitor</td><td>899</td><td>5</td>");
    html.append("</tr>");

    html.append("<tr>");
    html.append("<td>2</td><td>klawiatura</td><td>59</td><td>10</td>");
    html.append("</tr>");

    html.append("</table>");
    html.append("</body>");
    html.append("</html>");

    return html.toString();
}
