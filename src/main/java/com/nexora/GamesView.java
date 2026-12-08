package com.nexora;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("games")
public class GamesView extends VerticalLayout {

    public GamesView() {

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        getStyle()
                .set("background", "#0b0b18")
                .set("color", "white")
                .set("min-height", "100vh");

        // Navbar
        HorizontalLayout navbar = new HorizontalLayout();
        navbar.setWidthFull();
        navbar.setAlignItems(Alignment.CENTER);
        navbar.setJustifyContentMode(JustifyContentMode.BETWEEN);

        H2 logo = new H2("NEXORA");
        logo.getStyle()
                .set("color", "#9b5cff")
                .set("margin", "0");

        HorizontalLayout navLinks = new HorizontalLayout();
        navLinks.setSpacing(true);

        Anchor home = new Anchor("/", "Home");
        Anchor games = new Anchor("/games", "Games");
        Anchor software = new Anchor("/software", "Software");
        Anchor about = new Anchor("/about", "About");

        for (Anchor link : new Anchor[]{home, games, software, about}) {
            link.getStyle()
                    .set("color", "white")
                    .set("text-decoration", "none")
                    .set("font-weight", "bold");
            navLinks.add(link);
        }

        navbar.add(logo, navLinks);

        // Page Title
        H1 title = new H1("Explore Games");
        title.getStyle()
                .set("color", "white")
                .set("margin-top", "30px");

        Paragraph subtitle = new Paragraph(
                "Discover your favorite games in one place."
        );
        subtitle.getStyle().set("color", "#aaaaaa");

        // Search
        TextField searchField = new TextField();
        searchField.setPlaceholder("Search for games...");
        searchField.setClearButtonVisible(true);
        searchField.setWidth("350px");

        // Games Container
        HorizontalLayout gamesContainer = new HorizontalLayout();
        gamesContainer.setWidthFull();
        gamesContainer.setPadding(false);
        gamesContainer.setSpacing(true);
        gamesContainer.getStyle()
                .set("flex-wrap", "wrap");

        // GTA Vice City Card
        Div gtaCard = new Div();
        gtaCard.setWidth("280px");

        gtaCard.getStyle()
                .set("background", "#17172b")
                .set("border", "1px solid #292947")
                .set("border-radius", "15px")
                .set("padding", "15px")
                .set("box-sizing", "border-box");

        Image cover = new Image(
                "/images/gta-vice-city.jpg",
                "GTA Vice City Cover"
        );

        cover.setWidthFull();
        cover.setHeight("170px");

        cover.getStyle()
                .set("object-fit", "cover")
                .set("border-radius", "10px");

        H2 gameName = new H2("GTA Vice City");
        gameName.getStyle()
                .set("color", "white")
                .set("font-size", "21px")
                .set("margin-top", "15px");

        Paragraph category = new Paragraph("Action / Open World");
        category.getStyle()
                .set("color", "#a78bfa");

        Paragraph description = new Paragraph(
                "Explore Vice City in this classic open-world adventure."
        );
        description.getStyle()
                .set("color", "#bbbbbb");

        Anchor detailsLink = new Anchor(
                "/games/gta-vice-city",
                "View Details"
        );

        detailsLink.getStyle()
                .set("display", "inline-block")
                .set("background", "#8055e8")
                .set("color", "white")
                .set("padding", "10px 18px")
                .set("border-radius", "8px")
                .set("text-decoration", "none")
                .set("font-weight", "bold");

        gtaCard.add(
                cover,
                gameName,
                category,
                description,
                detailsLink
        );

        gamesContainer.add(gtaCard);

        // Search Filter
        searchField.addValueChangeListener(event -> {
            String search = event.getValue()
                    .trim()
                    .toLowerCase();

            gtaCard.setVisible(
                    "gta vice city".contains(search)
                            || search.isEmpty()
            );
        });

        add(
                navbar,
                title,
                subtitle,
                searchField,
                gamesContainer
        );
    }
}