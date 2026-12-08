package com.nexora;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class HomeView extends VerticalLayout {

    private final String background = "#0B0F19";
    private final String cardColor = "#151B2B";
    private final String purple = "#8B5CF6";

    public HomeView() {

        setSizeFull();
        setPadding(false);
        setSpacing(false);

        getStyle()
                .set("background", background)
                .set("color", "white")
                .set("font-family", "Arial, sans-serif");

        createNavbar();
        createHero();
        createGamesSection();
        createSoftwareSection();
        createFooter();
    }

    private void navigate(String route) {
        getUI().ifPresent(ui -> ui.navigate(route));
    }

    private void createNavbar() {

        H2 logo = new H2("NEXORA");
        logo.getStyle()
                .set("color", purple)
                .set("margin", "0")
                .set("font-weight", "900")
                .set("letter-spacing", "2px");

        Button home = navButton("Home", "");
        Button games = navButton("Games", "games");
        Button software = navButton("Software", "software");
        Button about = navButton("About", "about");

        TextField search = new TextField();
        search.setPlaceholder("Search games & software...");
        search.setPrefixComponent(VaadinIcon.SEARCH.create());
        search.setClearButtonVisible(true);
        search.setWidth("230px");

        search.getStyle()
                .set("--vaadin-input-field-background", cardColor)
                .set("--vaadin-input-field-border-color", "#30394D")
                .set("--vaadin-input-field-value-color", "white");

        HorizontalLayout links = new HorizontalLayout(
                home, games, software, about
        );

        links.setAlignItems(Alignment.CENTER);
        links.setSpacing(true);

        HorizontalLayout navbar = new HorizontalLayout(
                logo, links, search
        );

        navbar.setWidthFull();
        navbar.setAlignItems(Alignment.CENTER);
        navbar.setJustifyContentMode(JustifyContentMode.BETWEEN);
        navbar.setPadding(true);

        navbar.getStyle()
                .set("padding", "18px 6%")
                .set("border-bottom", "1px solid #222B3D")
                .set("flex-wrap", "wrap")
                .set("gap", "15px");

        add(navbar);
    }

    private Button navButton(String text, String route) {

        Button button = new Button(text);

        button.getStyle()
                .set("background", "transparent")
                .set("color", "#CBD5E1")
                .set("font-weight", "600")
                .set("cursor", "pointer");

        button.addClickListener(event -> navigate(route));

        return button;
    }

    private void createHero() {

        H1 title = new H1("YOUR DIGITAL WORLD");
        title.getStyle()
                .set("font-size", "clamp(32px, 6vw, 58px)")
                .set("font-weight", "900")
                .set("margin", "0")
                .set("color", "white");

        H2 subtitle = new H2("GAMES & SOFTWARE");
        subtitle.getStyle()
                .set("color", purple)
                .set("font-size", "clamp(20px, 3vw, 30px)")
                .set("margin", "10px 0");

        Paragraph description = new Paragraph(
                "Discover your next favorite game and essential PC software."
        );

        description.getStyle()
                .set("color", "#AAB4C8")
                .set("font-size", "17px")
                .set("max-width", "550px")
                .set("text-align", "center");

        Button explore = new Button(
                "EXPLORE GAMES",
                VaadinIcon.GAMEPAD.create()
        );

        explore.getStyle()
                .set("background", purple)
                .set("color", "white")
                .set("font-weight", "bold")
                .set("border-radius", "8px")
                .set("padding", "12px 25px");

        explore.addClickListener(event -> navigate("games"));

        VerticalLayout hero = new VerticalLayout(
                title, subtitle, description, explore
        );

        hero.setWidthFull();
        hero.setAlignItems(Alignment.CENTER);
        hero.setJustifyContentMode(JustifyContentMode.CENTER);
        hero.setPadding(true);

        hero.getStyle()
                .set("min-height", "390px")
                .set("background",
                        "radial-gradient(circle at center, #252052 0%, #101526 45%, #0B0F19 100%)")
                .set("text-align", "center")
                .set("padding", "65px 20px");

        add(hero);
    }

    private void createGamesSection() {

        H2 heading = sectionTitle("FEATURED GAMES");

        Paragraph description = sectionDescription(
                "Explore games for your Windows PC."
        );

        HorizontalLayout cards = new HorizontalLayout(
                createCard("ACTION GAMES", "Discover action-packed adventures."),
                createCard("SPORTS GAMES", "Explore your favorite sports games."),
                createCard("OPEN WORLD", "Explore huge worlds and adventures.")
        );

        cards.setWidthFull();
        cards.setSpacing(true);
        cards.getStyle().set("flex-wrap", "wrap");

        Button viewAll = new Button(
                "View All Games",
                VaadinIcon.ARROW_RIGHT.create()
        );

        viewAll.addClickListener(event -> navigate("games"));

        viewAll.getStyle()
                .set("background", "transparent")
                .set("color", "#A78BFA")
                .set("font-weight", "bold");

        VerticalLayout section = new VerticalLayout(
                heading, description, cards, viewAll
        );

        styleSection(section);
        add(section);
    }

    private void createSoftwareSection() {

        H2 heading = sectionTitle("POPULAR SOFTWARE");

        Paragraph description = sectionDescription(
                "Useful applications for your Windows PC."
        );

        HorizontalLayout cards = new HorizontalLayout(
                createCard("PRODUCTIVITY", "Tools to improve your workflow."),
                createCard("MULTIMEDIA", "Apps for audio and video."),
                createCard("UTILITIES", "Essential tools for your PC.")
        );

        cards.setWidthFull();
        cards.setSpacing(true);
        cards.getStyle().set("flex-wrap", "wrap");

        Button viewAll = new Button(
                "View All Software",
                VaadinIcon.ARROW_RIGHT.create()
        );

        viewAll.addClickListener(event -> navigate("software"));

        viewAll.getStyle()
                .set("background", "transparent")
                .set("color", "#A78BFA")
                .set("font-weight", "bold");

        VerticalLayout section = new VerticalLayout(
                heading, description, cards, viewAll
        );

        styleSection(section);
        add(section);
    }

    private H2 sectionTitle(String text) {

        H2 heading = new H2(text);
        heading.getStyle()
                .set("color", "white")
                .set("font-size", "25px")
                .set("font-weight", "800")
                .set("margin", "0");

        return heading;
    }

    private Paragraph sectionDescription(String text) {

        Paragraph paragraph = new Paragraph(text);
        paragraph.getStyle()
                .set("color", "#8D99AE")
                .set("margin-top", "5px");

        return paragraph;
    }

    private VerticalLayout createCard(
            String title, String description) {

        H3 name = new H3(title);
        name.getStyle()
                .set("color", "white")
                .set("font-size", "18px");

        Paragraph info = new Paragraph(description);
        info.getStyle().set("color", "#AAB4C8");

        Button view = new Button(
                "Explore",
                VaadinIcon.ARROW_RIGHT.create()
        );

        view.addClickListener(event -> {
            if (title.equals("PRODUCTIVITY")
                    || title.equals("MULTIMEDIA")
                    || title.equals("UTILITIES")) {
                navigate("software");
            } else {
                navigate("games");
            }
        });

        view.getStyle()
                .set("background", "transparent")
                .set("color", "#A78BFA")
                .set("font-weight", "bold");

        VerticalLayout card = new VerticalLayout(name, info, view);

        card.setWidth("240px");
        card.setMinHeight("170px");
        card.setPadding(true);
        card.setSpacing(true);

        card.getStyle()
                .set("background", cardColor)
                .set("border", "1px solid #29334A")
                .set("border-radius", "12px")
                .set("box-sizing", "border-box")
                .set("flex-grow", "1")
                .set("transition", "0.2s");

        return card;
    }

    private void styleSection(VerticalLayout section) {

        section.setWidthFull();
        section.setPadding(true);
        section.setSpacing(true);

        section.getStyle()
                .set("padding", "45px 6%")
                .set("box-sizing", "border-box");
    }

    private void createFooter() {

        Paragraph footer = new Paragraph(
                "© 2026 NEXORA - Games & Software. All rights reserved."
        );

        footer.getStyle()
                .set("color", "#778198")
                .set("text-align", "center")
                .set("font-size", "13px");

        HorizontalLayout footerLayout = new HorizontalLayout(footer);

        footerLayout.setWidthFull();
        footerLayout.setJustifyContentMode(
                JustifyContentMode.CENTER
        );
        footerLayout.setPadding(true);

        footerLayout.getStyle()
                .set("border-top", "1px solid #222B3D")
                .set("padding", "20px");

        add(footerLayout);
    }
}