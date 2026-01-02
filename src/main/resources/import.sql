-- Insert in Genders table
INSERT INTO Genders(name,url_image) VALUES ('Action','https://thumbs.dreamstime.com/z/sale-action-shopping-comic-text-speech-bubble-vector-isolated-icon-template-promo-discount-sound-effect-cloud-color-phrase-88212817.jpg?ct=jpe');
INSERT INTO Genders(name) VALUES ('Comedy');
INSERT INTO Genders(name) VALUES ('Drama');
INSERT INTO Genders(name,url_image) VALUES ('Horror','https://i.guim.co.uk/img/media/fd806ba9bf45eb5c0e87e3d4f9fa1582d62133c6/0_182_6000_3600/master/6000.jpg?width=1900&dpr=2&s=none&crop=none');
INSERT INTO Genders(name) VALUES ('Romance');
INSERT INTO Genders(name) VALUES ('Cartoon');

-- Insert in Actors table
INSERT INTO Actors(name,url_image) VALUES ('Keanu Reeves', 'https://upload.wikimedia.org/wikipedia/commons/3/33/Reuni%C3%A3o_com_o_ator_norte-americano_Keanu_Reeves_%2846806576944%29_%28cropped%29.jpg');
INSERT INTO Actors(name,url_image) VALUES ('Liam Neeson', 'https://encrypted-tbn2.gstatic.com/licensed-image?q=tbn:ANd9GcQtFXAIw2NO8O2AWVgpts5oS7loN2QKU74xtdxfpcoWmdMtcsQZy9wzN57bwkorP6ZO-THmn0oEIstIKII');
INSERT INTO Actors(name,url_image) VALUES ('Gal Gadot', 'https://media.vogue.mx/photos/5e4197885a3e7b0009531bbc/2:3/w_2240,c_limit/oscar-2020-gal-gadot.jpg');
INSERT INTO Actors(name,url_image) VALUES ('Robert Downey Jr', 'https://media.gq.com.mx/photos/5ffa22129274cd36fe35681a/16:9/w_2240,c_limit/robert-downey-jr-star-wars.jpg');
INSERT INTO Actors(name,url_image) VALUES ('Kate Winslet', 'https://hips.hearstapps.com/hmg-prod/images/kate-winslet-attends-the-uk-premiere-of-lee-at-the-odeon-news-photo-1735923008.pjpeg?crop=0.651xw:0.958xh;0.170xw,0.0425xh&resize=1800:*');

-- Insert in Movies table
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('Vuelta al Futuro', '1985-07-03',1);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('El Exorcista', '2001-03-09',4);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('Mi Pobre Angelito', '1985-07-03',1);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('El Exorcista 2', '2001-03-09',4);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('Vuelta al Futuro 2', '1985-07-03',1);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('El Exorcista Final', '2001-03-09',4);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('Vuelta al Futuro 3', '1985-07-03',1);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('El Exorcista Remake', '2001-03-09',4);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('Vuelta al Futuro Remake', '1985-07-03',1);
INSERT INTO Movies(tittle,release_date,gender_id) VALUES ('Avatar', '2001-03-09',4);

-- Insert in MOVIES_ACTORS table
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (1,1);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (2,2);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (3,3);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (4,4);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (5,5);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (5,6);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (4,7);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (3,8);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (2,9);
INSERT INTO MOVIES_ACTORS (ACTORS_ID,MOVIE_ID) VALUES (1,10);