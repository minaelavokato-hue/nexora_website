package com.nexora;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route("software")
public class SoftwareView extends VerticalLayout {

    public SoftwareView() {

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        getStyle()
                .set("background", "#0B0F19")
                .set("color", "white")
                .set("font-family", "Arial")
                .set("overflow-y", "auto");

        H2 logo = new H2("NEXORA");
        logo.getStyle().set("color", "#8B5CF6");

        RouterLink home = new RouterLink("Home", HomeView.class);
        home.getStyle().set("color", "#AAB4C8");

        H1 title = new H1("SOFTWARE LIBRARY");
        title.getStyle().set("color", "#8B5CF6");

        Paragraph subtitle = new Paragraph(
                "Discover useful software for your Windows PC."
        );
        subtitle.getStyle().set("color", "#AAB4C8");

        H2 comingSoon = new H2("More Software Coming Soon");
        comingSoon.getStyle().set("color", "white");

        Paragraph info = new Paragraph(
                "Software applications will be added here soon."
        );
        info.getStyle().set("color", "#AAB4C8");

        HorizontalLayout navbar = new HorizontalLayout(logo, home);
        navbar.setWidthFull();
        navbar.setAlignItems(Alignment.CENTER);
        navbar.setJustifyContentMode(JustifyContentMode.BETWEEN);

        add(navbar, title, subtitle, comingSoon, info);
    }
}