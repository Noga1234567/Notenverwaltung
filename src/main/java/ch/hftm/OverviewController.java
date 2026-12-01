package ch.hftm;

import java.io.IOException;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.TreeEntry;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;

public class OverviewController {

    @FXML
    private Label welcomeTxt;

    @FXML
    private TreeView<TreeEntry> tree;

    @FXML
    public void initialize() {

        welcomeTxt.setText("Welcome " + App.getUser().getUsername());
        TreeItem<TreeEntry> root = new TreeItem<>(new TreeEntry() {
            @Override
            public String getDetails() {
                return "All";
            }

            @Override
            public String getType() {
                return null;
            }

            @Override
            public String getTypeAndTitle() {
                return null;
            }
        });
        root.setExpanded(true);

        for (Semester s : App.getUser().getSemester()) {
            TreeItem<TreeEntry> semesterEntry = new TreeItem<>(s);
            root.getChildren().add(semesterEntry);
            for (Course c : s.getCourses()) {
                TreeItem<TreeEntry> courseEntry = new TreeItem<>(c);
                semesterEntry.getChildren().add(courseEntry);
                for (Mark m : c.getMarks()) {
                    courseEntry.getChildren().add(new TreeItem<>(m));
                }
            }
        }

        tree.setCellFactory(tv -> {
            TreeCell<TreeEntry> cell = new TreeCell<>() {
                @Override
                protected void updateItem(TreeEntry item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(item.getDetails());
                    }
                }
            };

            PauseTransition singleClickTimer = new PauseTransition(Duration.millis(200));

            cell.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> {
                if (e.getClickCount() >= 2)
                    e.consume();
            });

            cell.setOnMouseClicked(e -> {
                if (e.getButton() == MouseButton.PRIMARY) {
                    if (e.getClickCount() == 1) {
                        singleClickTimer.setOnFinished(ce -> {
                            TreeItem<TreeEntry> clicked = cell.getTreeItem();
                            //TODO NG hier könnte man auskommentieren, dann würde nur die pfeil öffnen und beim anwählen kommen buttons für neues hinzufügen
                            if (clicked != null && !clicked.isLeaf())
                                clicked.setExpanded(!clicked.isExpanded());
                        });
                        singleClickTimer.playFromStart();
                    } else if (e.getClickCount() == 2) {
                        singleClickTimer.stop();

                        if (cell.getItem() != root.getValue()) {
                            App.setEditObject(cell.getItem());
                            try {
                                App.setSceneRoot("edit");
                            } catch (IOException e1) {
                                System.out.println("Edit page could not be found" + e1.getLocalizedMessage());
                                e1.printStackTrace();
                            }
                        }
                    }
                }
            });
            return cell;
        });

        tree.setRoot(root);
    }
    
    @FXML
    private void logout() throws IOException {
        App.setUser(null);
        App.setSceneRoot("login");
    }

}
