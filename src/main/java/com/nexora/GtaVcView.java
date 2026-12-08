package com.nexora;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("games/gta-vice-city")
public class GtaVcView extends VerticalLayout {

    private static final String MEGA_LINK =
            "https://mega.nz/file/C7JhhQ5I#qXgrgSw0a2j9hoWmkCLVlZFwFKuU1QQ_yUIO8Jty4Ck";

    private static final String TERABOX_LINK =
            "https://1024terabox.com/s/1pkXhCs3bnSdhYdZ5omkV6g";

    public GtaVcView() {
        setSizeFull();
        setPadding(true);
        setSpacing(true);

        getStyle()
                .set("background", "#0b0b18")
                .set("color", "white")
                .set("font-family", "Arial")
                .set("align-items", "center");

        createNavbar();

        H1 title = new H1("Grand Theft Auto: Vice City");
        title.getStyle()
                .set("color", "#a855f7")
                .set("text-align", "center");

        Image cover = new Image(
                "/images/gta-vice-city.jpg",
                "GTA Vice City Cover"
        );

        cover.setWidth("300px");
        cover.getStyle()
                .set("border-radius", "15px")
                .set("box-shadow", "0 0 25px #7c3aed");

        add(title, cover);

        Div about = createBox("About The Game");
        about.add(new Paragraph(
                "Grand Theft Auto: Vice City is an open-world action-adventure " +
                        "game set in a fictional city inspired by Miami in the 1980s. " +
                        "Play as Tommy Vercetti and explore the city."
        ));
        add(about);

        Div information = createBox("Game Information");
        addInfo(information, "Release Year", "2002");
        addInfo(information, "Developer", "Rockstar North");
        addInfo(information, "Publisher", "Rockstar Games");
        addInfo(information, "Genre", "Action / Adventure / Open World");
        addInfo(information, "Platform", "PC - Windows");
        addInfo(information, "Main Character", "Tommy Vercetti");
        add(information);

        Div requirements = createBox("System Requirements");
        addInfo(requirements, "Operating System", "Windows");
        addInfo(requirements, "Processor", "1 GHz or better");
        addInfo(requirements, "Memory", "256 MB RAM or better");
        addInfo(requirements, "Storage", "Approximately 1.5 GB");
        addInfo(requirements, "Graphics", "DirectX compatible graphics");
        add(requirements);

        Div downloads = createBox("Download Section");
        downloads.add(new Paragraph("Choose a download option:"));

        Button megaButton = new Button("Download from MEGA");
        styleDownloadButton(megaButton);
        megaButton.addClickListener(event ->
                getUI().ifPresent(ui -> ui.getPage().open(MEGA_LINK))
        );

        Button teraButton = new Button("Download from TeraBox");
        styleDownloadButton(teraButton);
        teraButton.addClickListener(event ->
                getUI().ifPresent(ui -> ui.getPage().open(TERABOX_LINK))
        );

        downloads.add(megaButton, teraButton);

        Paragraph note = new Paragraph(
                "Download links are provided by external hosting services."
        );
        note.getStyle().set("color", "#999999");

        downloads.add(note);
        add(downloads);

        Button backButton = new Button("Back to Games");
        backButton.addClickListener(event ->
                getUI().ifPresent(ui -> ui.navigate("games"))
        );

        styleDownloadButton(backButton);
        add(backButton);
    }

    private void createNavbar() {
        Div navbar = new Div();

        navbar.getStyle()
                .set("display", "flex")
                .set("flex-wrap", "wrap")
                .set("justify-content", "center")
                .set("gap", "25px")
                .set("padding", "15px")
                .set("width", "100%");

        addNavLink(navbar, "Home", "");
        addNavLink(navbar, "Games", "games");
        addNavLink(navbar, "Software", "software");
        addNavLink(navbar, "About", "about");

        add(navbar);
    }

    private void addNavLink(Div navbar, String text, String route) {
        Anchor link = new Anchor("/" + route, text);

        link.getStyle()
                .set("color", "#c084fc")
                .set("text-decoration", "none")
                .set("font-weight", "bold");

        navbar.add(link);
    }

    private Div createBox(String heading) {
        Div box = new Div();
        box.setWidth("min(750px, 95%)");

        box.getStyle()
                .set("background", "#17172b")
                .set("padding", "22px")
                .set("border-radius", "15px")
                .set("border", "1px solid #39305c")
                .set("box-sizing", "border-box");

        H2 title = new H2(heading);
        title.getStyle().set("color", "#a78bfa");

        box.add(title);

        return box;
    }

    private void addInfo(Div box, String label, String value) {
        Paragraph info = new Paragraph(label + ": " + value);
        info.getStyle().set("color", "#dddddd");
        box.add(info);
    }

    private void styleDownloadButton(Button button) {
        button.getStyle()
                .set("background", "#7c3aed")
                .set("color", "white")
                .set("border-radius", "10px")
                .set("padding", "12px 22px")
                .set("font-weight", "bold")
                .set("cursor", "pointer")
                .set("margin", "5px");
    }
}