"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring GUI interaction.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly in a given direction."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)  # Moving right
    segment_size = 20
    
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    expected_head_position = (120, 100)  # Moved one segment_size to the right
    assert snake.get_head_position() == expected_head_position


def test_food_generation():
    """Test that food generates at a valid position."""
    # Arrange
    grid_width = 20
    grid_height = 20
    segment_size = 20
    
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # Position should change after generation
    assert original_position != new_position
    # Position should be within grid bounds
    x, y = new_position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size


def test_collision_detection():
    """Test that collision detection works for food, boundaries, and self."""
    # Arrange
    snake = Snake((100, 100), (1, 0), 20)
    food = Food(40, 30, 20)
    # Place food at snake head position
    food.position = (100, 100)
    
    # Act & Assert - Food collision
    assert Collision.check_food_collision(snake, food) == True
    
    # Arrange - Move snake away from food
    snake.move()
    # Act & Assert - No food collision
    assert Collision.check_food_collision(snake, food) == False
    
    # Arrange - Create boundary collision
    boundary_snake = Snake((0, 100), (-1, 0), 20)  # Head at left edge
    # Act & Assert - Boundary collision
    assert Collision.check_boundary_collision(boundary_snake, 800, 600) == True
    
    # Arrange - Create self collision
    self_collision_snake = Snake((100, 100), (1, 0), 20)
    self_collision_snake.move()  # Move to create body
    self_collision_snake.move()  # Move again to make head hit body
    # Act & Assert - Self collision
    assert Collision.check_self_collision(self_collision_snake) == True


def test_game_loop_integration():
    """Test that the main game loop integrates components properly."""
    # Arrange
    with patch('pygame.display.set_mode') as mock_display_mode, \
         patch('pygame.time.Clock') as mock_clock_class, \
         patch('pygame.event.get') as mock_event_get:
        
        # Mock the display mode to avoid GUI initialization
        mock_display_mode.return_value = MagicMock()
        
        # Mock the clock to avoid timing issues
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        
        # Mock events to simulate a quit event
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        game = Game(800, 600, 40, 30, 20)
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "game_over"
        # Verify that pygame was initialized and quit
        # (These checks would require more complex mocking)