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
    """Test that Game initializes correctly with default parameters."""
    game = Game()
    
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that Snake initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    assert snake.head == initial_pos
    assert len(snake.body) == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that Food initializes correctly."""
    food = Food(40, 30, 20)
    
    # Position should be set initially
    assert food.position is not None
    # Position should be within grid bounds
    x, y = food.position
    assert 0 <= x < 40 * 20
    assert 0 <= y < 30 * 20


def test_collision_initialization():
    """Test that Collision initializes correctly."""
    collision = Collision(40, 30, 20)
    
    assert collision._grid_width == 40
    assert collision._grid_height == 30
    assert collision._segment_size == 20


def test_snake_movement():
    """Test that Snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Store initial head position
    old_head = snake.head
    
    # Move snake
    snake.move()
    
    # Head should have moved right (default direction)
    expected_new_head = (old_head[0] + 20, old_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that Snake grows correctly when instructed."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    initial_length = len(snake.body)
    
    # Grow snake
    snake.grow()
    
    # Body should have grown by one segment
    assert len(snake.body) == initial_length + 1


def test_food_generation_no_collision():
    """Test that Food generates without colliding with snake."""
    snake_body = [(100, 100), (80, 100), (60, 100)]  # Three segments
    food = Food(40, 30, 20)
    
    # Generate new food position
    food.generate_food(snake_body)
    
    # Generated position should not collide with snake
    assert food.position not in snake_body


def test_wall_collision_detection():
    """Test that Wall collision is detected correctly."""
    collision = Collision(40, 30, 20)
    
    # Test position inside grid - should not collide
    inside_pos = (100, 100)
    assert not collision.check_wall_collision(inside_pos)
    
    # Test position outside grid - should collide
    outside_pos = (-10, 100)
    assert collision.check_wall_collision(outside_pos)
    
    outside_pos = (810, 100)
    assert collision.check_wall_collision(outside_pos)


def test_self_collision_detection():
    """Test that Self collision is detected correctly."""
    collision = Collision(40, 30, 20)
    
    # Test snake that doesn't collide with itself
    safe_body = [(100, 100), (80, 100), (60, 100)]
    assert not collision.check_self_collision(safe_body)
    
    # Test snake that collides with itself
    colliding_body = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert collision.check_self_collision(colliding_body)


def test_food_collision_detection():
    """Test that Food collision is detected correctly."""
    collision = Collision(40, 30, 20)
    
    # Test head position matching food position
    snake_head = (100, 100)
    food_pos = (100, 100)
    assert collision.check_food_collision(snake_head, food_pos)
    
    # Test head position not matching food position
    snake_head = (100, 100)
    food_pos = (120, 100)
    assert not collision.check_food_collision(snake_head, food_pos)


@patch('pygame.event.get')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_run_loop(mock_clock, mock_display, mock_event_get):
    """Test that Game can run a basic game loop iteration."""
    # Mock pygame behaviors
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game(screen_width=400, screen_height=300, grid_width=20, grid_height=15)
    
    # Mock the rendering and update methods to avoid actual pygame calls
    with patch.object(game, '_update') as mock_update, \
         patch.object(game, '_render') as mock_render:
        
        # Run one iteration of the game loop
        game.run_game()
        
        # Verify that update and render were called
        mock_update.assert_called_once()
        mock_render.assert_called_once()
        
        # Verify that clock.tick was called
        mock_clock_instance.tick.assert_called_once_with(10)