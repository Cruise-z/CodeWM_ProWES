"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    assert snake.segment_size == 20
    assert snake.segments == [initial_position]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    # Position should be set during initialization
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original head position
    original_head = snake.get_head_position()
    
    # Move snake
    snake.move()
    
    # Head should have moved
    new_head = snake.get_head_position()
    assert new_head != original_head
    assert new_head == (120, 100)  # Moved right by segment_size


def test_snake_growth():
    """Test that the Snake grows correctly when eating food."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original segment count
    original_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Length should increase by 1
    assert len(snake.segments) == original_length + 1


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (though technically possible to be the same)
    # We're mainly checking that the method executes without error
    new_position = food.get_position()
    assert new_position is not None


def test_collision_detection():
    """Test that Collision detects collisions correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test food collision
    snake_head = (40, 40)
    food_position = (40, 40)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test non-collision
    food_position = (60, 60)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test boundary collision (inside)
    snake_head = (40, 40)
    assert collision.check_boundary_collision(snake_head) is False
    
    # Test boundary collision (outside)
    snake_head = (-10, 40)
    assert collision.check_boundary_collision(snake_head) is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_clock, mock_event_get, 
                  mock_display_set_mode, mock_pygame_init):
    """Test that the game can run without errors."""
    # Mock pygame functions to avoid actual display
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_display_set_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    # Create game instance
    game = Game()
    
    # Mock the update and draw methods to avoid actual rendering
    with patch.object(game, 'update') as mock_update, \
         patch.object(game, 'draw') as mock_draw:
        
        # Call run_game - this should not raise exceptions
        result = game.run_game()
        
        # Verify expected behavior
        assert result in ["win", "lose"]
        mock_pygame_init.assert_called_once()
        mock_pygame_quit.assert_called_once()