package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.Picture;
import com.example.bayt.Model.Ticket;
import com.example.bayt.Repository.PictureRepository;
import com.example.bayt.Repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PictureService {

    private final PictureRepository pictureRepository;
    private final TicketRepository ticketRepository;

    public List<Picture> getAllPictures() {
        return pictureRepository.findAll();
    }

    public void addPicture(Picture picture) {
        Ticket ticket = ticketRepository.findTicketById(picture.getTicketId());
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }
        pictureRepository.save(picture);
    }

    public void updatePicture(Integer id, Picture picture) {
        Picture oldPicture = pictureRepository.findPictureById(id);
        if (oldPicture == null) {
            throw new ApiException("Picture not found");
        }

        Ticket ticket = ticketRepository.findTicketById(picture.getTicketId());
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }

        oldPicture.setFormat(picture.getFormat());
        oldPicture.setPosted_by(picture.getPosted_by());
        oldPicture.setUrl(picture.getUrl());
        oldPicture.setTicketId(picture.getTicketId());
        pictureRepository.save(oldPicture);
    }

    public void deletePicture(Integer id) {
        Picture picture = pictureRepository.findPictureById(id);
        if (picture == null) {
            throw new ApiException("Picture not found");
        }
        pictureRepository.delete(picture);
    }


}