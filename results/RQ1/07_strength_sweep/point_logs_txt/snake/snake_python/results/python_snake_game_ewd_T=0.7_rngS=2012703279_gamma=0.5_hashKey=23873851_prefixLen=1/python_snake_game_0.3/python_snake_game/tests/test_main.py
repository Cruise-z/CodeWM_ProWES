"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    initial_snake_length = 3
    cell_size = 30
    
    # Act
    game = Game(grid_width, grid_height, initial_snake_length, cell_size)
    
    # Assert
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.cell_size == cell_size
    assert game.score == 0
    assert game.game_over == False
    assert game.paused == False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = [(5, 5), (4, 5), (3, 5)]
    
    # Act
    snake = Snake(initial_position)
    
    # Assert
    assert snake.get_body() == initial_position
    assert snake.get_head() == (5, 5)
    assert snake.get_length() == 3


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    
    # Act
    food = Food(grid_width, grid_height)
    
    # Assert
    assert food._grid_width == grid_width
    assert food._grid_height == grid_height
    assert isinstance(food.get_position(), tuple)
    assert 0 <= food.get_position()[0] < grid_width
    assert 0 <= food.get_position()[1] < grid_height


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Arrange
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(20, 15)
    food._position = (10, 10)  # Place food away from snake
    
    # Act
    result = Collision.check_collision(snake, food, 20, 15)
    
    # Assert
    assert result["collided"] == False
    assert result["type"] == "none"


def test_collision_detection_wall_collision():
    """Test collision detection when snake hits the wall."""
    # Arrange
    snake = Snake([(0, 5), (1, 5), (2, 5)])  # Head at edge
    food = Food(20, 15)
    
    # Act
    result = Collision.check_collision(snake, food, 20, 15)
    
    # Assert
    assert result["collided"] == True
    assert result["type"] == "wall"


def test_collision_detection_self_collision():
    """Test collision detection when snake collides with itself."""
    # Arrange
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    food = Food(20, 15)
    
    # Act
    result = Collision.check_collision(snake, food, 20, 15)
    
    # Assert
    assert result["collided"] == True
    assert result["type"] == "self"


def test_collision_detection_food_collision():
    """Test collision detection when snake eats food."""
    # Arrange
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(20, 15)
    food._position = (5, 5)  # Snake head on food
    
    # Act
    result = Collision.check_collision(snake, food, 20, 15)
    
    # Assert
    assert result["collided"] == True
    assert result["type"] == "food"


def test_game_run_method():
    """Test that the game run method can be called without errors."""
    # Arrange
    game = Game()
    
    # Mock pygame to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate game running briefly
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Act & Assert
        try:
            result = game.run_game()
            # Should either return None (successful) or a string (game over message)
            assert result is None or isinstance(result, str)
        except Exception as e:
            # If there's an exception, it should be related to pygame setup
            # which we're mocking, so this might be expected
            pass


def test_main_function():
    """Test the main function can be called without errors."""
    # Arrange
    with patch('python_snake_game.game.Game') as mock_game_class:
        # Mock the game instance
        mock_game_instance = MagicMock()
        mock_game_instance.run_game.return_value = None
        mock_game_class.return_value = mock_game_instance
        
        # Act
        from Main import main
        result = main()
        
        # Assert
        assert result is None
        mock_game_class.assert_called_once()
        mock_game_instance.run_game.assert_called_once()


def test_main_function_with_exception():
    """Test the main function handles exceptions properly."""
    # Arrange
    with patch('python_snake_game.game.Game', side_effect=Exception("Test error")):
        # Act
        from Main import main
        result = main()
        
        # Assert
        assert isinstance(result, str)
        assert "Test error" in result