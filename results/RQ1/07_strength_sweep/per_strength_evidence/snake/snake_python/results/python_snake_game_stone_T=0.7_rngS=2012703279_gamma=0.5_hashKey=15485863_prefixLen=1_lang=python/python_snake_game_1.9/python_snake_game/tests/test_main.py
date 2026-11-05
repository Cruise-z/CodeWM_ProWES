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
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_speed=10)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.initial_speed == 10
    assert game.score == 0
    assert game.game_over is False
    assert game.speed == 10
    assert game.snake is not None
    assert game.food is not None
    assert game.screen is not None
    assert game.clock is not None


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    assert snake.head == initial_pos
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.position is not None


def test_collision_wall_detection():
    """Test wall collision detection logic."""
    # Test collision with left boundary
    assert Collision.check_wall_collision((0, 100), 800, 600, 20) is True
    
    # Test collision with top boundary
    assert Collision.check_wall_collision((100, 0), 800, 600, 20) is True
    
    # Test collision with right boundary
    assert Collision.check_wall_collision((800, 100), 800, 600, 20) is True
    
    # Test collision with bottom boundary
    assert Collision.check_wall_collision((100, 600), 800, 600, 20) is True
    
    # Test no collision
    assert Collision.check_wall_collision((100, 100), 800, 600, 20) is False


def test_collision_self_detection():
    """Test self collision detection logic."""
    # Test with no collision
    segments = [(100, 100), (80, 100), (60, 100)]
    assert Collision.check_self_collision(segments) is False
    
    # Test with collision
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert Collision.check_self_collision(segments) is True


def test_collision_food_detection():
    """Test food collision detection logic."""
    # Test collision
    assert Collision.check_food_collision((100, 100), (100, 100), 20) is True
    
    # Test no collision
    assert Collision.check_food_collision((100, 100), (120, 100), 20) is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (120, 100)


def test_snake_growth():
    """Test that the snake grows correctly when eating food."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Grow snake
    snake.grow()
    
    assert snake.length == 2
    assert snake.head == (100, 100)


def test_food_generation():
    """Test that food generates at valid positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    initial_pos = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    assert food.position != initial_pos
    
    # Position should be within grid bounds
    assert 0 <= food.position[0] < 800  # 40 * 20
    assert 0 <= food.position[1] < 600  # 30 * 20


def test_game_reset():
    """Test that the game resets correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_speed=10)
    
    # Modify game state
    game.score = 50
    game.game_over = True
    game.speed = 15
    
    # Reset game
    game._reset_game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game.speed == 10
    assert game.snake.length == 1
    assert game.snake.head == (400, 300)  # Center of screen


@patch('pygame.display.get_init')
@patch('pygame.quit')
@patch('pygame.display.flip')
@patch('pygame.time.Clock.tick')
@patch('pygame.event.get')
@patch('pygame.draw.rect')
@patch('pygame.font.Font')
def test_game_run(mock_font, mock_draw, mock_event_get, mock_tick, mock_flip, mock_quit, mock_display_init):
    """Integration test for basic game flow."""
    # Mock pygame functions
    mock_display_init.return_value = True
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Create game and run for one iteration
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_speed=10)
    
    # Mock the necessary methods to prevent actual pygame calls
    with patch.object(game, '_handle_events') as mock_handle_events, \
         patch.object(game, '_update_game_state') as mock_update, \
         patch.object(game, '_render') as mock_render:
        
        # Run one iteration of the game loop
        game.run_game()
        
        # Verify that the methods were called
        mock_handle_events.assert_called_once()
        mock_update.assert_called_once()
        mock_render.assert_called_once()
        
        # Verify pygame quit was called
        mock_quit.assert_called_once()