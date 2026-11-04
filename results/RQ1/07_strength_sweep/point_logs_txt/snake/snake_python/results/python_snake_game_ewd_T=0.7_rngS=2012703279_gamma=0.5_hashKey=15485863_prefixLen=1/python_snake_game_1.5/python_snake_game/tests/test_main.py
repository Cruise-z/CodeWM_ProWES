"""
Automated tests for the Python Snake Game.

This file contains protocol-compliant tests that verify the basic
runtime wiring and one small core rule of the game.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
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
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.get_head_position() == (220, 200)  # Should move right by segment_size


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    snake.move()
    
    # Assert
    assert len(snake.get_all_positions()) == 2  # Head + 1 segment
    assert snake.get_head_position() == (220, 200)


def test_food_generation():
    """Test that food generates at a random position."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert old_position != new_position  # Position should change
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_wall_collision_detection():
    """Test that wall collision is detected correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake positioned at the edge
    snake = Snake((0, 0))  # At top-left corner
    
    # Act & Assert
    assert collision.check_wall_collision(snake) is True
    
    # Create a snake positioned inside the grid
    snake_inside = Snake((100, 100))
    assert collision.check_wall_collision(snake_inside) is False


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake that will collide with itself
    snake = Snake((100, 100))
    snake.grow()  # Grow once
    snake.move()  # Move to create collision
    
    # Act & Assert
    assert collision.check_self_collision(snake) is True


def test_food_collision_detection():
    """Test that food collision is detected correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake at the same position as food
    snake = Snake((20, 20))
    food = Food(grid_width, grid_height, segment_size)
    food.position = (20, 20)  # Match positions
    
    # Act & Assert
    assert collision.check_food_collision(snake, food) is True
    
    # Create a snake at different position
    snake_different = Snake((40, 40))
    assert collision.check_food_collision(snake_different, food) is False


def test_game_loop_integration():
    """Test integration of game components in a simple scenario."""
    # Arrange
    game = Game(800, 600, 40, 30, 20)
    
    # Mock pygame methods to avoid actual rendering
    with patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Mock clock.tick to prevent actual delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event handling to simulate key press
        mock_events.return_value = [
            MagicMock(type=pygame.KEYDOWN, key=pygame.K_RIGHT)
        ]
        
        # Act
        # Run a few iterations of the game loop
        game.running = True
        game.handle_input()
        game.update()
        game.draw()
        
        # Assert
        # Basic assertions to ensure no exceptions occur
        assert game.running is True
        assert game.game_over is False
        assert game.score == 0  # No food eaten yet


if __name__ == "__main__":
    pytest.main([__file__])