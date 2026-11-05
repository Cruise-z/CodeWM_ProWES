"""
Automated test suite for the Snake Game protocol compliance.

This module contains tests that verify the basic runtime wiring
and one small core rule of the Snake Game implementation.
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
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.segment_size == segment_size
    assert snake.segments == [initial_position]
    assert snake.direction == "RIGHT"
    assert not snake.grow_pending


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_width = 20
    grid_height = 20
    segment_size = 20
    
    # Act
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert food.position == (0, 0)
    assert food.is_eaten


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Assert
    assert collision.screen_width == screen_width
    assert collision.screen_height == screen_height
    assert collision.segment_size == segment_size


def test_game_run_game_method_returns_string():
    """Test that run_game method returns a string."""
    # Arrange
    game = Game()
    
    # Mock pygame functions to avoid actual window creation
    with patch('pygame.display.set_mode'), \
         patch('pygame.display.get_surface'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock'):
        
        # Setup mock events to immediately quit the game
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Act
        result = game.run_game()
        
        # Assert
        assert isinstance(result, str)


def test_snake_move_changes_position():
    """Test that snake movement changes position."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    initial_segments = snake.get_all_segments()
    snake.move()
    final_segments = snake.get_all_segments()
    
    # Assert
    assert len(final_segments) == len(initial_segments)
    # Since default direction is RIGHT, head should move right
    assert final_segments[0][0] > initial_segments[0][0]


def test_snake_grow_adds_segment():
    """Test that growing the snake adds a segment."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    initial_length = len(snake.get_all_segments())
    snake.grow()
    snake.move()  # Move to actually grow
    final_length = len(snake.get_all_segments())
    
    # Assert
    assert final_length == initial_length + 1


def test_food_generation_does_not_overlap_with_snake():
    """Test that food is generated at non-snake positions."""
    # Arrange
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    food = Food(grid_width=20, grid_height=20, segment_size=20)
    
    # Act
    food.generate_food(snake_segments)
    food_position = food.get_position()
    
    # Assert
    assert food_position not in snake_segments


def test_collision_detection_wall():
    """Test wall collision detection."""
    # Arrange
    collision = Collision(800, 600, 20)
    head_position = (-10, 100)  # Outside left wall
    
    # Act
    result = collision.check_wall_collision(head_position)
    
    # Assert
    assert result is True


def test_collision_detection_no_wall():
    """Test wall collision detection when not colliding."""
    # Arrange
    collision = Collision(800, 600, 20)
    head_position = (100, 100)  # Inside bounds
    
    # Act
    result = collision.check_wall_collision(head_position)
    
    # Assert
    assert result is False


def test_collision_detection_self():
    """Test self collision detection."""
    # Arrange
    collision = Collision(800, 600, 20)
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    
    # Act
    result = collision.check_self_collision(segments)
    
    # Assert
    assert result is True


def test_collision_detection_no_self():
    """Test self collision detection when not colliding."""
    # Arrange
    collision = Collision(800, 600, 20)
    segments = [(100, 100), (80, 100), (60, 100)]  # No collision
    
    # Act
    result = collision.check_self_collision(segments)
    
    # Assert
    assert result is False


def test_collision_detection_food():
    """Test food collision detection."""
    # Arrange
    collision = Collision(800, 600, 20)
    snake_head = (100, 100)
    food_position = (100, 100)  # Same position
    
    # Act
    result = collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is True


def test_collision_detection_no_food():
    """Test food collision detection when not colliding."""
    # Arrange
    collision = Collision(800, 600, 20)
    snake_head = (100, 100)
    food_position = (120, 100)  # Different position
    
    # Act
    result = collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is False