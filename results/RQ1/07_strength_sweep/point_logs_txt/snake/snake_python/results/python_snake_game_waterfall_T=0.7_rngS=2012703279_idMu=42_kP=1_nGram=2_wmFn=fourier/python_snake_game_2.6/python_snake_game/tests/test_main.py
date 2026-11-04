"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the fundamental game components.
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
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.fps == 10
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_initialization():
    """Test that Snake initializes correctly with default parameters."""
    snake = Snake()
    
    assert snake.segment_size == 20
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)
    assert not snake.grow_pending


def test_food_initialization():
    """Test that Food initializes correctly with default parameters."""
    food = Food()
    
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20
    assert food.position == (0, 0)
    assert food.is_eaten is True


def test_collision_initialization():
    """Test that Collision initializes correctly with default parameters."""
    collision = Collision()
    
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_move():
    """Test that Snake moves correctly in its current direction."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Move the snake
    snake.move()
    
    # Check that the head moved correctly
    expected_head = (120, 100)  # Moving right by 20 units
    assert snake.get_head_position() == expected_head
    
    # Check that the body shifted
    assert len(snake.segments) == 1


def test_snake_change_direction():
    """Test that Snake changes direction correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)


def test_snake_grow():
    """Test that Snake grows when grow() is called."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Grow the snake
    snake.grow()
    
    # Check that growth is pending
    assert snake.grow_pending is True
    
    # Move to actually grow
    snake.move()
    
    # Check that the snake now has two segments
    assert len(snake.segments) == 2
    assert snake.grow_pending is False


def test_food_generation():
    """Test that Food generates food at valid positions."""
    food = Food(grid_width=20, grid_height=20, segment_size=20)
    snake_segments = []
    
    # Generate food
    food.generate_food(snake_segments)
    
    # Check that food is no longer marked as eaten
    assert food.is_eaten is False
    
    # Check that food position is within bounds
    x, y = food.get_position()
    assert 0 <= x < 400  # 20 * 20 grid with 20 pixel segments
    assert 0 <= y < 400


def test_collision_wall():
    """Test wall collision detection."""
    collision = Collision(screen_width=400, screen_height=400, segment_size=20)
    
    # Test collision with left wall
    assert collision.check_wall_collision((-10, 100)) is True
    
    # Test collision with top wall
    assert collision.check_wall_collision((100, -10)) is True
    
    # Test collision with right wall
    assert collision.check_wall_collision((410, 100)) is True
    
    # Test collision with bottom wall
    assert collision.check_wall_collision((100, 410)) is True
    
    # Test no collision
    assert collision.check_wall_collision((100, 100)) is False


def test_collision_snake():
    """Test snake self-collision detection."""
    collision = Collision()
    head_pos = (100, 100)
    body_positions = [(80, 100), (60, 100), (100, 100)]  # Head position in body
    
    # Test collision with self
    assert collision.check_snake_collision(head_pos, body_positions) is True
    
    # Test no collision
    body_positions_no_collision = [(80, 100), (60, 100), (40, 100)]
    assert collision.check_snake_collision(head_pos, body_positions_no_collision) is False


def test_collision_food():
    """Test food collision detection."""
    collision = Collision()
    head_pos = (100, 100)
    food_pos = (100, 100)
    
    # Test collision with food
    assert collision.check_food_collision(head_pos, food_pos) is True
    
    # Test no collision
    food_pos_no_collision = (120, 100)
    assert collision.check_food_collision(head_pos, food_pos_no_collision) is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.quit')
def test_game_run_game(mock_quit, mock_clock, mock_display, mock_init):
    """Test that Game.run_game runs without errors."""
    # Setup mocks
    mock_screen = MagicMock()
    mock_display.return_value = mock_screen
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game()
    
    # Mock the update_state and render methods to avoid full pygame rendering
    with patch.object(game, '_update_state') as mock_update, \
         patch.object(game, '_render') as mock_render:
        
        # Run the game for a short period
        result = game.run_game()
        
        # Check that pygame was initialized and quit
        mock_init.assert_called_once()
        mock_quit.assert_called_once()
        
        # Check that game loop ran at least once
        assert result in ["quit", "game_over"]
        
        # Check that update and render were called
        assert mock_update.called
        assert mock_render.called