package com.moonkeyeu.core.api.launch.model.launch;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.BatchSize;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "launch_images", schema = "moonkey_db")
public class LaunchImages {

    @Id
    @Column(name = "id")
    @EqualsAndHashCode.Include
    private Long imageId;
    @Basic
    @Column(name = "name")
    private String imageName;
    @Basic
    @Column(name = "image_url")
    private String imageUrl;
    @Basic
    @Column(name = "thumbnail_url")
    private String thumbnailUrl;
    @Basic
    @Column(name = "credit")
    private String credit;
    @OneToMany(mappedBy = "launchImage")
    @BatchSize(size = 100)
    private Set<Launch> launches;
}
