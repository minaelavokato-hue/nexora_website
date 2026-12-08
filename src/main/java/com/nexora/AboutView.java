package com.nexora;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route("about")
public class AboutView extends VerticalLayout {

    public AboutView() {

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        getStyle()
                .set("background", "#0B0F19")
                .set("color", "white")
                .set("font-family", "Arial");

        H2 logo = new H2("NEXORA");
        logo.getStyle().set("color", "#8B5CF6");

        RouterLink home = new RouterLink("Home", HomeView.class);
        home.getStyle().set("color", "#AAB4C8");

        HorizontalLayout navbar = new HorizontalLayout(logo, home);
        navbar.setWidthFull();
        navbar.setAlignItems(Alignment.CENTER);
        navbar.setJustifyContentMode(JustifyContentMode.BETWEEN);

        H1 title = new H1("ABOUT NEXORA");
        title.getStyle()
                .set("color", "#8B5CF6")
                .set("font-size", "36px");

        H2 subtitle = new H2("Your Digital World");
        subtitle.getStyle().set("color", "white");

        Paragraph description = new Paragraph(
                "NEXORA is a platform dedicated to PC games " +
                        "and useful Windows software. Our goal is to make " +
                        "discovering games and applications simple and easy."
        );

        description.getStyle()
                .set("color", "#AAB4C8")
                .set("font-size", "17px")
                .set("line-height", "1.8")
                .set("max-width", "650px");

        H2 mission = new H2("Our Mission");
        mission.getStyle().set("color", "#8B5CF6");

        Paragraph missionText = new Paragraph(
                "To build a useful destination for PC gamers " +
                        "and software users."
        );

        missionText.getStyle().set("color", "#AAB4C8");

        add(
                navbar,
                title,
                subtitle,
                description,
                mission,
                missionText
        );
    }
}