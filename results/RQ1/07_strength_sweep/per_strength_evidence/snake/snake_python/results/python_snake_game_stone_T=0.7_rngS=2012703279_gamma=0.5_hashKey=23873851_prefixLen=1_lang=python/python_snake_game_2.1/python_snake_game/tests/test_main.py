"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are working correctly. It verifies that the game can be instantiated
and run without errors, and that core game mechanics function properly.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert snake.segment_size == 20
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    # Position should be set during initialization
    assert food.position is not None


def test_collision_check_food_collision():
    """Test the food collision detection logic."""
    # Arrange
    snake_head = (100, 100)
    food_position = (100, 100)
    segment_size = 20
    
    # Act
    result = Collision.check_food_collision(snake_head, food_position, segment_size)
    
    # Assert
    assert result is True


def test_collision_check_boundary_collision():
    """Test the boundary collision detection logic."""
    # Arrange
    snake_head = (800, 300)  # At right boundary
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    result = Collision.check_boundary_collision(snake_head, screen_width, 
                                              screen_height, segment_size)
    
    # Assert
    assert result is True


def test_collision_check_self_collision():
    """Test the self collision detection logic."""
    # Arrange
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    segment_size = 20
    
    # Act
    result = Collision.check_self_collision(snake_segments, segment_size)
    
    # Assert
    assert result is True


def test_game_run_without_pygame():
    """Test that game can be instantiated and run without actually running pygame."""
    # Arrange
    game = Game()
    
    # Mock pygame functions to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Setup mocks for events
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Setup clock mock
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "success"


def test_snake_movement():
    """Test that snake moves in the correct direction."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (120, 100)  # Should move right by segment_size (20)
    assert snake.get_head_position() == expected_position


def test_snake_growth():
    """Test that snake grows when instructed."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.get_segments()) == 2
    # Tail should be at the same position as the original head
    assert snake.get_segments()[-1] == (100, 100)


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    
    # Act
    snake.change_direction((0, -1))  # Up
    
    # Assert
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not work)
    snake.change_direction((0, 1))  # Down
    assert snake.direction == (0, -1)  # Should remain unchanged


def test_food_generation():
    """Test that food generates at a valid position."""
    # Arrange
    food = Food()
    
    # Act
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert old_position != new_position
    # Check that position is within bounds
    assert 0 <= new_position[0] < food.screen_width
    assert 0 <= new_position[1] < food.screen_height
    # Check that position aligns with grid
    assert new_position[0] % food.segment_size == 0
    assert new_position[1] % food.segment_size == 0


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Arrange
    game = Game()
    
    # Test boundary collision
    # Manually set snake to hit boundary
    game.snake = Snake(initial_position=(800, 300))  # Right boundary
    game.snake.direction = (1, 0)  # Moving right
    
    # Act
    game.update()
    
    # Assert
    assert game.game_over is True


def test_score_increase():
    """Test that score increases when food is eaten."""
    # Arrange
    game = Game()
    
    # Manually set food to be at snake head position
    game.snake = Snake(initial_position=(0, 0))
    game.food = Food(segment_size=20)
    game.food.position = (0, 0)  # Same position as snake head
    
    # Act
    game.update()
    
    # Assert
    assert game.score == 10
    assert len(game.snake.get_segments()) == 2  # Snake should have grown


def test_import_structure():
    """Test that all required modules can be imported correctly."""
    # This test ensures the package structure works as designed
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify we can create instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None