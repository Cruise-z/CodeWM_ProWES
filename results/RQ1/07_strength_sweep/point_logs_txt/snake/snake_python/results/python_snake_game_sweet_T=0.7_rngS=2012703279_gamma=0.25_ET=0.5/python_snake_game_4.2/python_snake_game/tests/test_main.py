"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game, Game)
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify that the game has correct default values
    assert game._grid_width == 20
    assert game._grid_height == 20
    assert game._screen_width == 800
    assert game._screen_height == 600


def test_core_rule_food_generation():
    """Test that food generation works correctly and avoids snake segments."""
    # Create a snake at a known position
    snake = Snake((5, 5))
    
    # Create food with a small grid to make testing easier
    food = Food(10, 10)
    
    # Generate food and verify it's not at the snake's head
    food.generate_food(snake.segments)
    assert food.position != (5, 5)
    
    # Test with a snake that occupies multiple positions
    snake = Snake((0, 0))
    snake.grow()  # This should add a segment at (1, 0)
    snake.move()  # This moves the snake to (1, 0) and adds a new head at (2, 0)
    
    # Generate food and verify it doesn't overlap with snake segments
    food.generate_food(snake.segments)
    snake_positions = set(snake.segments)
    assert food.position not in snake_positions


def test_collision_detection():
    """Test core collision detection functionality."""
    # Create a simple game setup
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test no collision case
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision case
    food._position = (5, 5)  # Place food where snake head is
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test wall collision case
    snake = Snake((-1, 5))  # Head positioned outside left boundary
    result = collision.check_collision(snake, food)
    assert result == "wall"
    
    # Test self collision case
    snake = Snake((5, 5))
    snake.grow()  # Make snake longer
    snake.move()  # Move snake so head touches body
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert snake.head == (5, 5)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (6, 5)
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (6, 6)
    
    # Move snake left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (5, 6)
    
    # Move snake up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (5, 5)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert len(snake.segments) == 1
    
    # Grow snake
    snake.grow()
    snake.move()  # This should now add a new segment
    
    # Check that snake grew
    assert len(snake.segments) == 2
    assert snake.head == (6, 5)  # New head position after moving right
    
    # Grow again
    snake.grow()
    snake.move()  # This should now add another segment
    
    # Check that snake grew again
    assert len(snake.segments) == 3
    assert snake.head == (7, 5)  # New head position after moving right again


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_run(mock_clock, mock_flip, mock_display, mock_init):
    """Test that the game can be run without errors."""
    # Mock pygame functions to avoid actual rendering
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    mock_display.return_value = MagicMock()
    
    # Create a game instance
    game = Game()
    
    # Mock the game loop to run only once
    with patch.object(game, '_handle_events') as mock_handle_events, \
         patch.object(game, '_update_game_state') as mock_update, \
         patch.object(game, '_draw_game') as mock_draw:
        
        # Set game over to True immediately to end the loop quickly
        game._game_over = True
        
        # Call run_game
        result = game.run_game()
        
        # Verify that the game runs and returns a result
        assert result is not None
        assert isinstance(result, str)
        
        # Verify that the game methods were called
        mock_handle_events.assert_called()
        mock_update.assert_called()
        mock_draw.assert_called()
        mock_init.assert_called()


def test_game_state_accessors():
    """Test game state accessors work correctly."""
    game = Game()
    
    # Check initial state
    assert game.is_game_over() == False
    assert game.get_score() == 0
    
    # Set game over and check
    game._game_over = True
    assert game.is_game_over() == True
    
    # Set score and check
    game._score = 10
    assert game.get_score() == 10