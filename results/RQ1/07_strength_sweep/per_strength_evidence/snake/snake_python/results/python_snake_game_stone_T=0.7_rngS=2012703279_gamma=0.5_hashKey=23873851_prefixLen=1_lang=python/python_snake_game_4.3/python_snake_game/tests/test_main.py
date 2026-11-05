"""
Protocol-level test for the Snake game.

This test ensures basic runtime wiring and one small core rule
are working correctly according to the project design.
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
    """Test that Game initializes correctly."""
    game = Game(20, 20)
    
    assert game.score == 0
    assert game.game_over is False
    assert game._width == 20
    assert game._height == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_initialization():
    """Test that Snake initializes with correct default segments."""
    snake = Snake()
    
    expected_segments = [(10, 10), (9, 10), (8, 10)]
    assert snake.segments == expected_segments
    assert snake.head == (10, 10)


def test_food_initialization():
    """Test that Food initializes correctly."""
    food = Food(20, 20)
    
    # Position should be within bounds
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 20


def test_collision_boundary():
    """Test boundary collision detection."""
    # Create a snake at boundary
    snake = Snake([(0, 10)])  # Head at left boundary
    
    # Check collision with left boundary
    assert Collision.check_boundary_collision(snake, 20, 20) is True
    
    # Create a snake not at boundary
    snake2 = Snake([(5, 10)])
    
    # Check no collision
    assert Collision.check_boundary_collision(snake2, 20, 20) is False


def test_collision_self():
    """Test self collision detection."""
    # Create a snake that collides with itself
    snake = Snake([(10, 10), (9, 10), (8, 10), (10, 10)])  # Head collides with body
    
    assert Collision.check_self_collision(snake) is True
    
    # Create a snake that doesn't collide with itself
    snake2 = Snake([(10, 10), (9, 10), (8, 10)])
    
    assert Collision.check_self_collision(snake2) is False


def test_collision_food():
    """Test food collision detection."""
    # Create snake at food position
    snake = Snake([(10, 10)])
    food = Food(20, 20)
    food._position = (10, 10)  # Put food at snake head position
    
    assert Collision.check_food_collision(snake, food) is True
    
    # Create snake not at food position
    snake2 = Snake([(5, 5)])
    
    assert Collision.check_food_collision(snake2, food) is False


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake([(10, 10)])
    
    # Move right
    success = snake.move(20, 20)
    
    assert success is True
    assert snake.head == (11, 10)
    
    # Try to move into boundary
    snake2 = Snake([(19, 10)])  # Head at right boundary
    success2 = snake2.move(20, 20)
    
    assert success2 is False  # Should fail due to boundary collision


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake([(10, 10)])
    
    initial_length = len(snake.segments)
    
    snake.grow()
    
    assert len(snake.segments) == initial_length + 1
    assert snake.segments[-1] == snake.segments[-2]  # Last segment should match previous last segment


def test_snake_direction_change():
    """Test snake direction change logic."""
    snake = Snake()
    
    original_direction = snake._direction
    
    # Change to opposite direction (should not change)
    snake.change_direction((-1, 0))
    assert snake._direction == original_direction
    
    # Change to valid direction
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)


def test_food_regeneration():
    """Test food regeneration avoids snake segments."""
    snake = Snake([(5, 5), (6, 5), (7, 5)])
    food = Food(20, 20)
    
    # Manually set food to snake position to force regeneration
    food._position = (5, 5)
    
    # Regenerate food
    food.regenerate_food(snake.segments)
    
    # Food position should not overlap with snake
    assert food.position not in snake.segments


def test_game_reset():
    """Test game reset functionality."""
    game = Game(20, 20)
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._snake.grow()
    
    # Reset game
    game.reset()
    
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 3  # Default snake length
    assert game._snake.head == (10, 10)  # Default head position


def test_main_function_runtime_wiring():
    """Test that main function can be called without errors."""
    # Mock pygame.init to avoid actual initialization
    with patch('pygame.init') as mock_init:
        # Mock pygame.display.set_mode to avoid window creation
        with patch('pygame.display.set_mode') as mock_display:
            # Mock pygame.time.Clock to avoid time handling
            with patch('pygame.time.Clock') as mock_clock:
                # Mock pygame.event.get to return empty events
                with patch('pygame.event.get') as mock_events:
                    # Mock pygame.quit to avoid cleanup
                    with patch('pygame.quit') as mock_quit:
                        # Mock the actual game logic to prevent real rendering
                        with patch.object(Game, 'run_game', return_value='success'):
                            # Import main function after patches
                            from Main import main
                            
                            # Call main function
                            result = main()
                            
                            # Verify result
                            assert result == 'success'
                            
                            # Verify pygame calls were made
                            mock_init.assert_called_once()
                            mock_display.assert_called_once()
                            mock_clock.assert_called_once()
                            mock_events.assert_called_once()
                            mock_quit.assert_called_once()