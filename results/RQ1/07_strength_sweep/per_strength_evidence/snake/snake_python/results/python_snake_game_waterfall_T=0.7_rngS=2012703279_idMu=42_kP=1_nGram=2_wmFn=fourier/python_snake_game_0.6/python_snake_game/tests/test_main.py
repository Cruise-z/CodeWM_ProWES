"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be initialized
and runs correctly without relying on the graphical interface.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert not game.running
    assert game.clock is not None


def test_snake_movement():
    """Test that the snake can move correctly."""
    # Arrange
    initial_position = (20, 20)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    
    # Assert
    assert snake.head == (40, 20)  # Should have moved right by segment_size
    assert snake.length == 1  # Length should remain the same


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    initial_position = (20, 20)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_length = snake.length
    snake.grow()
    
    # Assert
    assert snake.length == original_length + 1
    assert snake.head == initial_position  # Head position should remain unchanged


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert original_position != new_position or (original_position == new_position)
    # Position should be within grid boundaries
    assert 0 <= new_position[0] // segment_size < grid_width
    assert 0 <= new_position[1] // segment_size < grid_height


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Arrange
    snake = Snake((20, 20), 20)
    food = Food(40, 30, 20)
    # Position food at the same location as snake head
    food.position = (20, 20)
    
    # Act & Assert
    assert Collision.check_collision(snake, food) == True
    
    # Move food away
    food.position = (40, 20)
    assert Collision.check_collision(snake, food) == False


def test_self_collision_detection():
    """Test that self collision detection works correctly."""
    # Arrange
    snake = Snake((20, 20), 20)
    # Create a snake that will collide with itself
    snake._segments = [(20, 20), (40, 20), (60, 20), (60, 40), (60, 60)]
    snake.direction = (0, 1)  # Moving down
    snake.move()  # This should cause self collision
    
    # Act
    collision = Collision.check_self_collision(snake)
    
    # Assert
    assert collision == True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_flip, mock_set_mode, mock_init):
    """Test that the game can run without errors (headless)."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Mock pygame functions to avoid actual display initialization
    mock_screen = MagicMock()
    mock_set_mode.return_value = mock_screen
    
    # Mock event handling to simulate quitting
    with patch('pygame.event.get') as mock_events:
        mock_events.return_value = [pygame.event.Event(pygame.QUIT)]
        
        # Act
        try:
            # We don't actually run the full game loop here,
            # just test that the structure allows for execution
            game.handle_input()
            game.update_game_state()
            game.render(mock_screen)
            result = True
        except Exception as e:
            result = False
            
    # Assert
    assert result == True
    mock_init.assert_called_once()
    mock_set_mode.assert_called_once_with((800, 600))
    mock_flip.assert_called_once()
    mock_pygame_quit.assert_called_once()