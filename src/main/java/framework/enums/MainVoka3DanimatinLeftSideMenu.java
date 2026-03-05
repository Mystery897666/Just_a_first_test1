
package framework.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum MainVoka3DanimatinLeftSideMenu {
    MEDICAL_ANIMATION("3D medical animation services", null, false),
    VISUALIZATION("Visualization for events", null, false),
    SCIENTIFIC_ANIMATION("3D scientific animation", "https://dev.voka.io/3d-scientific-animation-services/", true),
    PORTFOLIO("Portfolio", "https://dev.voka.io/our-medical-animation-video-portfolio/", true),
    COST_CALCULATOR("Cost calculator", "https://dev.voka.io/3d-medical-animation-cost-calculator/", true);

    private final String name;
    private final String url;
    private final boolean isLink;

    MainVoka3DanimatinLeftSideMenu(String name, String url, boolean isLink) {
        this.name = name;
        this.url = url;
        this.isLink = isLink;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public static List<List<String>> getExpectedData() {
        return Arrays.stream(values())
                .map(menu -> Arrays.asList(menu.name, menu.url))
                .collect(Collectors.toList());
    }
}

