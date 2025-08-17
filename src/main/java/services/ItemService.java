package services;

import dtos.ItemDTO;
import dtos.Response;
import org.springframework.web.multipart.MultipartFile;

public interface itemService {
    Response saveItem(ItemDTO itemDTO, MultipartFile imageFile);

    Response updateItem(ItemDTO itemDTO, MultipartFile imageFile);

    Response getAllItems();

    Response getItemById(Long id);

    Response deleteItem(Long id);

    Response searchItem(String input);
}
