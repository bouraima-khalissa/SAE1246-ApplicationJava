import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;

public class MainAppUI extends JFrame {

    // ATTRIBUTS PRINCIPAUX
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private Utilisateur utilisateurConnecte;
    private ArrayList<PlayListe> mesListesPersonnalisees;

    private JPanel cataloguePanel;
    private JPanel profilPanel;

    //SYSTEME DE NOTATION
    private int noteSelectionnee = 5;

    //LISTE GLOBALE DES COMPTES DE L'APP (Pour la recherche et le suivi)
    private ArrayList<Utilisateur> tousLesMembres;

    //CHARTE GRAPHIQUE ET COULEURS
    public static final Color PINK_SOFT = new Color(255, 225, 235);   // Fond général
    public static final Color PINK_HOT = new Color(255, 64, 129);     // Boutons et accents
    public static final Color PINK_DEEP = new Color(173, 20, 87);     // Texte principal
    public static final Color WHITE = Color.WHITE;
    public static final Color GOLD = new Color(255, 193, 7);          // Couleur des étoiles actives

    public MainAppUI() {
        // 1. Initialisation du catalogue global
        FactoryMedias.initDonnees();
        
        // 2. Initialisation de l'utilisateur connecté
        this.utilisateurConnecte = new Utilisateur("Cookie Lyon", "cookie@glitter.com");
        
        // 3. Initialisation d'utilisateurs
        this.tousLesMembres = new ArrayList<>();
        Utilisateur amie1 = new Utilisateur("Blair Waldorf", "blair@gossipgirl.com");
        Utilisateur amie2 = new Utilisateur("Regina George", "regina@plastics.com");
        Utilisateur amie3 = new Utilisateur("Serena van der Woodsen", "serena@gossip.com");
        Utilisateur amie4 = new Utilisateur("James St Patrick", "james@truth.com");

        this.tousLesMembres.add(amie1);
        this.tousLesMembres.add(amie2);
        this.tousLesMembres.add(amie3);
        this.tousLesMembres.add(amie4);

        // Ajout de deux utilisateurs dans nos abonnements
        this.utilisateurConnecte.suivreUtilisateur(amie1);
        this.utilisateurConnecte.suivreUtilisateur(amie2);

        // 4. Initialisation des listes
        this.mesListesPersonnalisees = new ArrayList<>();
        this.mesListesPersonnalisees.add(new PlayListe("Médias Vus", "28/05/2026"));
        this.mesListesPersonnalisees.add(new PlayListe("Médias à Voir", "28/05/2026"));
        this.mesListesPersonnalisees.add(new PlayListe("Mes pépites de 2026", "28/05/2026"));

        // Configuration de la fenêtre principale
        setTitle("✨ GLITTERBOXD ✨");
        setSize(1200, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(PINK_SOFT);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(PINK_SOFT);

        // Construction des différentes vues
        initNavbar();
        initCataloguePanel();
        initProfilPanel();
        
        cardPanel.add(cataloguePanel, "Catalogue");
        cardPanel.add(profilPanel, "Profil");

        add(cardPanel, BorderLayout.CENTER);
        cardLayout.show(cardPanel, "Catalogue");
    }

    // Barre de navigation
    private void initNavbar() {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(WHITE);
        navbar.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel logo = new JLabel("✨ GLITTERBOXD");
        logo.setFont(new Font("Serif", Font.ITALIC | Font.BOLD, 28));
        logo.setForeground(PINK_HOT);
        navbar.add(logo, BorderLayout.WEST);

        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 0));
        navButtons.setOpaque(false);

        JButton btnCat = createNavButton("Catalogue 🎬");
        JButton btnProf = createNavButton("Mon Espace Perso 👤");

        btnCat.addActionListener(e -> cardLayout.show(cardPanel, "Catalogue"));
        btnProf.addActionListener(e -> {
            refreshProfilPanel();
            cardLayout.show(cardPanel, "Profil");
        });

        navButtons.add(btnCat);
        navButtons.add(btnProf);
        navbar.add(navButtons, BorderLayout.CENTER);

        add(navbar, BorderLayout.NORTH);
    }

    // Affichage du catalogue
    private void initCataloguePanel() {
        cataloguePanel = new JPanel(new BorderLayout());
        cataloguePanel.setBackground(PINK_SOFT);
        cataloguePanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel title = new JLabel("Le feed des tendances absolues...");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(PINK_DEEP);
        title.setBorder(new EmptyBorder(0, 0, 20, 0));
        cataloguePanel.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 3, 25, 25));
        grid.setBackground(PINK_SOFT);

        for (Media m : FactoryMedias.catalogue) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(WHITE);
            card.setBorder(new LineBorder(PINK_SOFT, 2, true));

            // Affiche du média
            JLabel lblImage = new JLabel();
            lblImage.setHorizontalAlignment(JLabel.CENTER);
            lblImage.setPreferredSize(new Dimension(0, 180));
            ImageIcon iconCatalogue = chargerImage(m.getCheminImage(), 120, 180);
            if (iconCatalogue != null) {
                lblImage.setIcon(iconCatalogue);
            } else {
                lblImage.setText("🎬");
                lblImage.setFont(new Font("SansSerif", Font.PLAIN, 48));
            }

            JLabel lblTitre = new JLabel("  " + m.getTitre());
            lblTitre.setFont(new Font("SansSerif", Font.BOLD, 16));
            lblTitre.setForeground(PINK_DEEP);
            
            JLabel lblInfos = new JLabel("   " + m.getAnnee() + " | " + m.getGenre());
            lblInfos.setForeground(Color.GRAY);

            JPanel textPanel = new JPanel(new GridLayout(2, 1));
            textPanel.setOpaque(false);
            textPanel.add(lblTitre);
            textPanel.add(lblInfos);

            JButton btnVoir = new JButton("Ouvrir la fiche ✨");
            btnVoir.setBackground(PINK_HOT);
            btnVoir.setForeground(WHITE);
            btnVoir.setFont(new Font("SansSerif", Font.BOLD, 12));
            btnVoir.addActionListener(e -> openMediaDetail(m));

            card.add(lblImage, BorderLayout.NORTH);
            card.add(textPanel, BorderLayout.CENTER);
            card.add(btnVoir, BorderLayout.SOUTH);
            grid.add(card);
        }

        JScrollPane scroll = new JScrollPane(grid);
        scroll.setBorder(null);
        cataloguePanel.add(scroll, BorderLayout.CENTER);
    }

    // Consultation d'un media
    private void openMediaDetail(Media media) {
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBackground(WHITE);
        detailPanel.setBorder(new EmptyBorder(35, 45, 35, 45));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setOpaque(false);
        
        JLabel title = new JLabel(media.getTitre().toUpperCase());
        title.setFont(new Font("Serif", Font.BOLD, 36));
        title.setForeground(PINK_HOT);
        
        JLabel details = new JLabel("Réalisation : " + media.getRealisateur() + "  |  Genre : " + media.getGenre() + "  |  Année : " + media.getAnnee()
                + (media instanceof Film ? "  |  Durée : " + media.getDuree() + " min" : ""));
        details.setFont(new Font("SansSerif", Font.PLAIN, 15));
        details.setForeground(PINK_DEEP);
        
        headerPanel.add(title);
        headerPanel.add(details);
        detailPanel.add(headerPanel, BorderLayout.NORTH);

        // Affiche du média à gauche
        JLabel lblDetailImage = new JLabel();
        lblDetailImage.setHorizontalAlignment(JLabel.CENTER);
        lblDetailImage.setVerticalAlignment(JLabel.CENTER);
        lblDetailImage.setPreferredSize(new Dimension(180, 0));
        ImageIcon iconDetail = chargerImage(media.getCheminImage(), 160, 240);
        if (iconDetail != null) {
            lblDetailImage.setIcon(iconDetail);
        } else {
            lblDetailImage.setText("🎬");
            lblDetailImage.setFont(new Font("SansSerif", Font.PLAIN, 64));
        }
        detailPanel.add(lblDetailImage, BorderLayout.WEST);

        JPanel bodyPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        bodyPanel.setOpaque(false);

        // Notation par étoiles
        JPanel ratingBox = new JPanel(new GridBagLayout());
        ratingBox.setBackground(PINK_SOFT);
        ratingBox.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(PINK_HOT, 2), " NOTER ET DONNER SON AVIS ", 
                TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 14), PINK_DEEP));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;

        ratingBox.add(new JLabel("Ma note (1 à 5 étoiles) :"), gbc);

        gbc.gridy = 1;
        JPanel starsContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        starsContainer.setOpaque(false);
        JButton[] starButtons = new JButton[5];
        this.noteSelectionnee = 5;

        for (int i = 0; i < 5; i++) {
            final int currentStarIndex = i + 1;
            starButtons[i] = new JButton("★");
            starButtons[i].setFont(new Font("SansSerif", Font.BOLD, 22));
            starButtons[i].setForeground(GOLD);
            starButtons[i].setBorderPainted(false);
            starButtons[i].setContentAreaFilled(false);
            starButtons[i].setFocusPainted(false);

            starButtons[i].addActionListener(e -> {
                this.noteSelectionnee = currentStarIndex;
                for (int j = 0; j < 5; j++) {
                    if (j < currentStarIndex) {
                        starButtons[j].setText("★");
                        starButtons[j].setForeground(GOLD);
                    } else {
                        starButtons[j].setText("☆");
                        starButtons[j].setForeground(Color.GRAY);
                    }
                }
            });
            starsContainer.add(starButtons[i]);
        }
        ratingBox.add(starsContainer, gbc);

        gbc.gridy = 2;
        ratingBox.add(new JLabel("Mon retour écrit :"), gbc);

        gbc.gridy = 3;
        JTextArea txtCommentaire = new JTextArea(4, 25);
        txtCommentaire.setLineWrap(true);
        txtCommentaire.setWrapStyleWord(true);
        ratingBox.add(new JScrollPane(txtCommentaire), gbc);

        gbc.gridy = 4;
        JButton btnSubmitAvis = new JButton("Publier mon avis 💖");
        btnSubmitAvis.setBackground(PINK_HOT);
        btnSubmitAvis.setForeground(WHITE);
        btnSubmitAvis.addActionListener(e -> {
            String text = txtCommentaire.getText().trim();
            if(!text.isEmpty()) {
                utilisateurConnecte.noterMedia(media, this.noteSelectionnee, text);
                JOptionPane.showMessageDialog(this, "Avis et note de " + this.noteSelectionnee + "/5 enregistrés ! ✨");
                cardLayout.show(cardPanel, "Catalogue");
            } else {
                JOptionPane.showMessageDialog(this, "Merci de rédiger un commentaire. 🎀");
            }
        });
        ratingBox.add(btnSubmitAvis, gbc);
        bodyPanel.add(ratingBox);

        // Ajout d'un media dans une liste
        JPanel listBox = new JPanel(new GridBagLayout());
        listBox.setBackground(PINK_SOFT);
        listBox.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(PINK_HOT, 2), " ORGANISATION DANS MES LISTES ", 
                TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 14), PINK_DEEP));

        GridBagConstraints gbcL = new GridBagConstraints();
        gbcL.fill = GridBagConstraints.HORIZONTAL;
        gbcL.insets = new Insets(15, 15, 15, 15);
        gbcL.gridx = 0; gbcL.gridy = 0;

        listBox.add(new JLabel("Choisir une de mes listes :"), gbcL);

        gbcL.gridy = 1;
        JComboBox<String> comboListes = new JComboBox<>();
        for (PlayListe pl : mesListesPersonnalisees) {
            try {
                java.lang.reflect.Field fieldNom = pl.getClass().getDeclaredField("nom");
                fieldNom.setAccessible(true);
                comboListes.addItem((String) fieldNom.get(pl));
            } catch (Exception ex) {
                comboListes.addItem("Liste");
            }
        }
        listBox.add(comboListes, gbcL);

        gbcL.gridy = 2;
        JButton btnAddToList = new JButton("Ajouter à cette liste 📌");
        btnAddToList.setBackground(PINK_HOT);
        btnAddToList.setForeground(WHITE);
        btnAddToList.addActionListener(e -> {
            int selectedIndex = comboListes.getSelectedIndex();
            if(selectedIndex >= 0 && selectedIndex < mesListesPersonnalisees.size()) {
                PlayListe listeCible = mesListesPersonnalisees.get(selectedIndex);
                listeCible.ajouterMedia(media);
                JOptionPane.showMessageDialog(this, media.getTitre() + " ajouté à la liste !");
            }
        });
        listBox.add(btnAddToList, gbcL);
        bodyPanel.add(listBox);

        detailPanel.add(bodyPanel, BorderLayout.CENTER);

        // Panneau épisodes (uniquement pour les Séries)
        if (media instanceof Serie) {
            Serie serie = (Serie) media;
            JPanel episodesBox = new JPanel(new BorderLayout());
            episodesBox.setBackground(PINK_SOFT);
            episodesBox.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(PINK_HOT, 2), " LISTE DES ÉPISODES ",
                    TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 14), PINK_DEEP));

            JPanel episodesListPanel = new JPanel();
            episodesListPanel.setLayout(new BoxLayout(episodesListPanel, BoxLayout.Y_AXIS));
            episodesListPanel.setOpaque(false);

            ArrayList<Episode> episodes = serie.getEpisodes();
            if (episodes == null || episodes.isEmpty()) {
                episodesListPanel.add(new JLabel("  Aucun épisode disponible."));
            } else {
                for (Episode ep : episodes) {
                    JPanel rowEp = new JPanel(new BorderLayout());
                    rowEp.setOpaque(false);
                    rowEp.setBorder(new EmptyBorder(4, 6, 4, 6));

                    JLabel lblEp = new JLabel("S" + ep.getSaison() + "E" + ep.getNumero() + " — " + ep.getTitre());
                    lblEp.setFont(new Font("SansSerif", Font.PLAIN, 13));
                    lblEp.setForeground(PINK_DEEP);

                    JButton btnOuvrirEp = new JButton("Voir ▶");
                    btnOuvrirEp.setBackground(PINK_HOT);
                    btnOuvrirEp.setForeground(WHITE);
                    btnOuvrirEp.setFont(new Font("SansSerif", Font.BOLD, 11));
                    btnOuvrirEp.setFocusPainted(false);
                    btnOuvrirEp.addActionListener(e -> openEpisodeDetail(ep));

                    rowEp.add(lblEp, BorderLayout.CENTER);
                    rowEp.add(btnOuvrirEp, BorderLayout.EAST);
                    episodesListPanel.add(rowEp);
                }
            }
            episodesBox.add(new JScrollPane(episodesListPanel), BorderLayout.CENTER);
            detailPanel.add(episodesBox, BorderLayout.EAST);
        }

        JButton btnRetour = new JButton("← Annuler et retourner au catalogue");
        btnRetour.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnRetour.addActionListener(e -> cardLayout.show(cardPanel, "Catalogue"));
        detailPanel.add(btnRetour, BorderLayout.SOUTH);

        cardPanel.add(detailPanel, "Detail");
        cardLayout.show(cardPanel, "Detail");
    }

    // Consultation d'un épisode
    private void openEpisodeDetail(Episode ep) {
        JPanel epPanel = new JPanel(new BorderLayout());
        epPanel.setBackground(WHITE);
        epPanel.setBorder(new EmptyBorder(35, 45, 35, 45));

        JPanel epHeader = new JPanel(new GridLayout(3, 1));
        epHeader.setOpaque(false);

        JLabel epTitle = new JLabel("S" + ep.getSaison() + "E" + ep.getNumero() + " — " + ep.getTitre().toUpperCase());
        epTitle.setFont(new Font("Serif", Font.BOLD, 30));
        epTitle.setForeground(PINK_HOT);

        String serieName = ep.getSerie() != null ? ep.getSerie().getTitre() : "Série inconnue";
        JLabel epSerie = new JLabel("Série : " + serieName);
        epSerie.setFont(new Font("SansSerif", Font.BOLD, 16));
        epSerie.setForeground(PINK_DEEP);

        JLabel epInfos = new JLabel("Réalisation : " + ep.getRealisateur()
                + "  |  Genre : " + ep.getGenre()
                + "  |  Année : " + ep.getAnnee()
                + "  |  Durée : " + ep.getDuree() + " min");
        epInfos.setFont(new Font("SansSerif", Font.PLAIN, 14));
        epInfos.setForeground(Color.GRAY);

        epHeader.add(epTitle);
        epHeader.add(epSerie);
        epHeader.add(epInfos);
        epPanel.add(epHeader, BorderLayout.NORTH);

        JButton btnRetourSerie = new JButton("← Retour à la série");
        btnRetourSerie.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnRetourSerie.addActionListener(e -> {
            if (ep.getSerie() != null) {
                openMediaDetail(ep.getSerie());
            } else {
                cardLayout.show(cardPanel, "Catalogue");
            }
        });
        epPanel.add(btnRetourSerie, BorderLayout.SOUTH);

        cardPanel.add(epPanel, "EpisodeDetail_" + ep.getSaison() + "_" + ep.getNumero());
        cardLayout.show(cardPanel, "EpisodeDetail_" + ep.getSaison() + "_" + ep.getNumero());
    }

    private void initProfilPanel() {
        profilPanel = new JPanel(new BorderLayout());
        profilPanel.setBackground(PINK_SOFT);
        profilPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
    }

    // Actualisation du profil
    private void refreshProfilPanel() {
        profilPanel.removeAll();

        JLabel name = new JLabel("Mon Espace Personnel 👤 (Connecté en tant que : " + utilisateurConnecte.getPseudo() + ")");
        name.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 26));
        name.setForeground(PINK_DEEP);
        name.setBorder(new EmptyBorder(0, 0, 25, 0));
        profilPanel.add(name, BorderLayout.NORTH);

        JPanel mainGrid = new JPanel(new GridLayout(1, 3, 20, 0));
        mainGrid.setOpaque(false);

        // Gestion des listes et des supression 
        JPanel panelListes = new JPanel(new BorderLayout());
        panelListes.setBackground(WHITE);
        panelListes.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PINK_SOFT, 2), " MES LISTES DE MÉDIAS "));

        JPanel creationListeForm = new JPanel(new BorderLayout(5, 0));
        creationListeForm.setBackground(WHITE);
        creationListeForm.setBorder(new EmptyBorder(5, 5, 10, 5));
        JTextField txtNouvelleListe = new JTextField();
        JButton btnCreerListe = new JButton("+");
        btnCreerListe.setBackground(PINK_HOT);
        btnCreerListe.setForeground(WHITE);
        btnCreerListe.addActionListener(e -> {
            String nomL = txtNouvelleListe.getText().trim();
            if(!nomL.isEmpty()) {
                mesListesPersonnalisees.add(new PlayListe(nomL, "28/05/2026"));
                txtNouvelleListe.setText("");
                refreshProfilPanel();
            }
        });
        creationListeForm.add(new JLabel("Nouvelle :"), BorderLayout.WEST);
        creationListeForm.add(txtNouvelleListe, BorderLayout.CENTER);
        creationListeForm.add(btnCreerListe, BorderLayout.EAST);
        panelListes.add(creationListeForm, BorderLayout.NORTH);

        JPanel listesContenuPanel = new JPanel();
        listesContenuPanel.setLayout(new BoxLayout(listesContenuPanel, BoxLayout.Y_AXIS));
        listesContenuPanel.setBackground(WHITE);

        for (PlayListe pl : mesListesPersonnalisees) {
            String nomDeLaListe = "Liste";
            try {
                java.lang.reflect.Field f = pl.getClass().getDeclaredField("nom");
                f.setAccessible(true);
                nomDeLaListe = (String) f.get(pl);
            } catch(Exception ignored){}

            JPanel itemListePanel = new JPanel(new BorderLayout());
            itemListePanel.setBackground(PINK_SOFT);
            itemListePanel.setBorder(BorderFactory.createTitledBorder(nomDeLaListe.toUpperCase()));

            JPanel mediasDansListePanel = new JPanel();
            mediasDansListePanel.setLayout(new BoxLayout(mediasDansListePanel, BoxLayout.Y_AXIS));
            mediasDansListePanel.setOpaque(false);

            ArrayList<Media> listMed = pl.getMedias();
            if(listMed == null || listMed.isEmpty()) {
                mediasDansListePanel.add(new JLabel("  (Aucun média)"));
            } else {
                for (Media m : listMed) {
                    JPanel rowMedia = new JPanel(new BorderLayout());
                    rowMedia.setOpaque(false);
                    JLabel nameM = new JLabel(" • " + m.getTitre());
                    
                    JButton btnSuppr = new JButton("❌");
                    btnSuppr.setMargin(new Insets(0,2,0,2));
                    btnSuppr.addActionListener(e -> {
                        listMed.remove(m);
                        refreshProfilPanel();
                    });

                    rowMedia.add(nameM, BorderLayout.CENTER);
                    rowMedia.add(btnSuppr, BorderLayout.EAST);
                    mediasDansListePanel.add(rowMedia);
                }
            }
            itemListePanel.add(mediasDansListePanel, BorderLayout.CENTER);
            listesContenuPanel.add(itemListePanel);
        }
        panelListes.add(new JScrollPane(listesContenuPanel), BorderLayout.CENTER);
        mainGrid.add(panelListes);

        // Journal des avis
        JPanel panelAvis = new JPanel(new BorderLayout());
        panelAvis.setBackground(WHITE);
        panelAvis.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PINK_SOFT, 2), " MES CRITIQUES PUBLIÉES "));

        JPanel avisContainer = new JPanel();
        avisContainer.setLayout(new BoxLayout(avisContainer, BoxLayout.Y_AXIS));
        avisContainer.setBackground(WHITE);

        ArrayList<Avis> mesAvis = getAvisUtilisateur(utilisateurConnecte);
        if(mesAvis.isEmpty()) {
            avisContainer.add(new JLabel(" Aucun avis rédigé pour le moment."));
        } else {
            for(Avis av : mesAvis) {
                JPanel cardAvis = new JPanel(new BorderLayout());
                cardAvis.setBackground(PINK_SOFT);
                cardAvis.setBorder(new EmptyBorder(8,8,8,8));

                String etoilesAffichees = "★".repeat(Math.max(1, Math.min(5, av.getNote())));
                JLabel titleAvis = new JLabel(av.getMedia().getTitre() + " (" + etoilesAffichees + ")");
                
                String corpsCommentaire = "";
                try {
                    java.lang.reflect.Field fieldComm = av.getClass().getDeclaredField("commentaire");
                    fieldComm.setAccessible(true);
                    corpsCommentaire = (String) fieldComm.get(av);
                } catch(Exception e) { corpsCommentaire = "Avis enregistré."; }

                JLabel descAvis = new JLabel("« " + corpsCommentaire + " »");
                descAvis.setFont(new Font("SansSerif", Font.ITALIC, 11));

                cardAvis.add(titleAvis, BorderLayout.NORTH);
                cardAvis.add(descAvis, BorderLayout.CENTER);
                avisContainer.add(cardAvis);
                avisContainer.add(Box.createRigidArea(new Dimension(0, 8)));
            }
        }
        panelAvis.add(new JScrollPane(avisContainer), BorderLayout.CENTER);
        mainGrid.add(panelAvis);

        // Liste des abonnées abonnements
        JPanel panelSocial = new JPanel(new BorderLayout());
        panelSocial.setBackground(WHITE);
        panelSocial.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PINK_SOFT, 2), " RECHERCHE & ABONNEMENTS "));

        // Recherche d'un utilisateur par son nom
        JPanel searchForm = new JPanel(new BorderLayout(5, 0));
        searchForm.setBackground(WHITE);
        searchForm.setBorder(new EmptyBorder(8, 8, 12, 8));
        JTextField txtSearch = new JTextField();
        JButton btnQuickFollow = new JButton("Suivre ➕");
        btnQuickFollow.setBackground(PINK_HOT);
        btnQuickFollow.setForeground(WHITE);
        
        btnQuickFollow.addActionListener(e -> {
            String pseudoSaisi = txtSearch.getText().trim();
            if(!pseudoSaisi.isEmpty()) {
                // On vérifie si l'utilisateur existe déjà dans l'app, sinon on le crée
                Utilisateur cible = null;
                for(Utilisateur u : tousLesMembres) {
                    if(u.getPseudo().equalsIgnoreCase(pseudoSaisi)) {
                        cible = u;
                        break;
                    }
                }
                if(cible == null) {
                    cible = new Utilisateur(pseudoSaisi, pseudoSaisi.toLowerCase() + "@glitter.com");
                    tousLesMembres.add(cible);
                }
                
                if(!getSuivisUtilisateur(utilisateurConnecte).contains(cible)) {
                    utilisateurConnecte.suivreUtilisateur(cible);
                    JOptionPane.showMessageDialog(this, "Vous suivez maintenant " + pseudoSaisi + " ! ✨");
                } else {
                    JOptionPane.showMessageDialog(this, "Vous suivez déjà ce compte.");
                }
                txtSearch.setText("");
                refreshProfilPanel();
            }
        });
        
        searchForm.add(new JLabel("Chercher : "), BorderLayout.WEST);
        searchForm.add(txtSearch, BorderLayout.CENTER);
        searchForm.add(btnQuickFollow, BorderLayout.EAST);
        panelSocial.add(searchForm, BorderLayout.NORTH);

        // Liste des profils de l'application avec leur état (Suivre oui Suivi) en temps réel
        JPanel listMembresPanel = new JPanel();
        listMembresPanel.setLayout(new BoxLayout(listMembresPanel, BoxLayout.Y_AXIS));
        listMembresPanel.setBackground(WHITE);
        
        ArrayList<Utilisateur> listeAbonnementsActuels = getSuivisUtilisateur(utilisateurConnecte);

        for (Utilisateur membre : tousLesMembres) {
            JPanel rowMembre = new JPanel(new BorderLayout());
            rowMembre.setBackground(WHITE);
            rowMembre.setBorder(new EmptyBorder(5, 8, 5, 8));

            JLabel lblName = new JLabel("👤 " + membre.getPseudo());
            lblName.setFont(new Font("SansSerif", Font.PLAIN, 13));
            lblName.setForeground(PINK_DEEP);

            // Bouton suivre ou suivis
            JButton btnToggle = new JButton();
            boolean dejaSuivi = listeAbonnementsActuels.contains(membre);

            if (dejaSuivi) {
                btnToggle.setText("Suivi ✓");
                btnToggle.setBackground(Color.LIGHT_GRAY);
                btnToggle.setForeground(Color.DARK_GRAY);
            } else {
                btnToggle.setText("Suivre ➕");
                btnToggle.setBackground(PINK_HOT);
                btnToggle.setForeground(WHITE);
            }
            btnToggle.setFont(new Font("SansSerif", Font.BOLD, 11));
            btnToggle.setFocusPainted(false);

            btnToggle.addActionListener(evt -> {
                if (!getSuivisUtilisateur(utilisateurConnecte).contains(membre)) {
                    utilisateurConnecte.suivreUtilisateur(membre);
                    btnToggle.setText("Suivi ✓");
                    btnToggle.setBackground(Color.LIGHT_GRAY);
                    btnToggle.setForeground(Color.DARK_GRAY);
                    JOptionPane.showMessageDialog(this, "Abonnement validé pour : " + membre.getPseudo());
                    refreshProfilPanel();
                } else {
                    utilisateurConnecte.unfollow(membre);
                    btnToggle.setText("Suivre ➕");
                    btnToggle.setBackground(PINK_HOT);
                    btnToggle.setForeground(WHITE);
                    JOptionPane.showMessageDialog(this, "Vous ne suivez plus " + membre.getPseudo() + ".");
                    refreshProfilPanel();
                }
            });

            rowMembre.add(lblName, BorderLayout.CENTER);
            rowMembre.add(btnToggle, BorderLayout.EAST);
            
            listMembresPanel.add(rowMembre);
            listMembresPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        }

        panelSocial.add(new JScrollPane(listMembresPanel), BorderLayout.CENTER);
        mainGrid.add(panelSocial);

        profilPanel.add(mainGrid, BorderLayout.CENTER);
        profilPanel.revalidate();
        profilPanel.repaint();
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Avis> getAvisUtilisateur(Utilisateur u) {
        try {
            return (ArrayList<Avis>) u.getClass().getMethod("getMesAvis").invoke(u);
        } catch (Exception e) {
            try {
                java.lang.reflect.Field field = u.getClass().getDeclaredField("mesAvis");
                field.setAccessible(true);
                return (ArrayList<Avis>) field.get(u);
            } catch (Exception ex) { return new ArrayList<>(); }
        }
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Utilisateur> getSuivisUtilisateur(Utilisateur u) {
        try {
            return (ArrayList<Utilisateur>) u.getClass().getMethod("getUtilisateursSuivis").invoke(u);
        } catch (Exception e) {
            try {
                java.lang.reflect.Field field = u.getClass().getDeclaredField("utilisateursSuivis");
                field.setAccessible(true);
                return (ArrayList<Utilisateur>) field.get(u);
            } catch (Exception ex) { return new ArrayList<>(); }
        }
    }

    //chargement de l'image d'un média depuis le dossier images
    private ImageIcon chargerImage(String chemin, int largeur, int hauteur) {
        if (chemin == null) return null;

        String cheminNormalise = chemin.replace("/", java.io.File.separator);
        String workingDir = System.getProperty("user.dir");

        String[] tentatives = {
            cheminNormalise,
            workingDir + java.io.File.separator + cheminNormalise,
        };

        for (String path : tentatives) {
            java.io.File f = new java.io.File(path);
            if (f.exists()) {
                try {
                    java.awt.image.BufferedImage bi = javax.imageio.ImageIO.read(f);
                    if (bi == null) continue;
                    Image img = bi.getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
                    return new ImageIcon(img);
                } catch (Exception e) {
                    System.out.println("Erreur chargement image : " + e.getMessage());
                }
            }
        }
        return null;
    }

    private JButton createNavButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 15));
        b.setForeground(PINK_DEEP);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainAppUI().setVisible(true));
    }
}