"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify that game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (20, 20)
    snake = Snake(initial_position, 20)
    
    # Verify initial properties
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert snake.length == 1
    
    # Verify initial direction
    assert snake.direction == (1, 0)  # Right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30, 20)
    
    # Verify initial properties
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify that food position is set (we don't check exact position due to randomness)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(40, 30, 20)
    
    # Verify initial properties
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((20, 20), 20)
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head moved in the correct direction (right by default)
    expected_position = (40, 20)  # 20 + 1*20
    assert snake.head == expected_position
    
    # Verify the full segment positions
    positions = snake.get_positions()
    assert len(positions) == 1
    assert positions[0] == expected_position


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((20, 20), 20)
    
    # Store initial length
    initial_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == initial_length + 1
    
    # Verify the new segment is at the tail position
    tail = snake.get_positions()[-1]
    assert tail == (20, 20)  # Original head position becomes the new tail


def test_food_generation():
    """Test that Food generates positions correctly."""
    food = Food(40, 30, 20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Verify new position was generated
    new_position = food.get_position()
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    # Position should be within grid boundaries (converted to pixel coordinates)
    assert 0 <= new_position[0] < 800  # 40 * 20
    assert 0 <= new_position[1] < 600  # 30 * 20


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision(40, 30, 20)
    snake = Snake((20, 20), 20)
    
    # Test food collision (when snake head matches food position)
    food_position = (20, 20)
    assert collision.check_collision(snake.head, food_position) is True
    
    # Test wall collision (when snake head goes outside boundaries)
    snake_outside = Snake((-20, 20), 20)  # Head outside left boundary
    assert collision.check_wall_collision(snake_outside.head) is True
    
    # Test self collision (when snake head touches its own body)
    snake_self_collision = Snake((20, 20), 20)
    snake_self_collision.grow()  # Add a segment
    # Move head to same position as second segment
    snake_self_collision.move()
    assert collision.check_self_collision(snake_self_collision.head, 
                                          snake_self_collision.get_positions()) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    game = Game()
    
    # Test wall collision
    # Set snake to be at boundary
    game.snake = Snake((0, 20), 20)  # At left boundary
    game.update()
    assert game.game_over is True
    
    # Reset game
    game.__init__()
    
    # Test self collision
    # Create a snake that will collide with itself
    game.snake = Snake((20, 20), 20)
    game.snake.grow()
    # Move snake so head touches body
    game.snake.move()
    game.update()
    assert game.game_over is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_run_game(mock_pygame_quit, mock_flip, mock_set_mode, mock_pygame_init):
    """Test the main game loop execution."""
    # Mock pygame functions to avoid actual display creation
    mock_display = MagicMock()
    mock_set_mode.return_value = mock_display
    mock_pygame_init.return_value = None
    
    # Create a game instance
    game = Game()
    
    # Mock the event handling to simulate a quit event
    with patch('pygame.event.get') as mock_events:
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock key presses to prevent actual input handling
        with patch('pygame.key.get_pressed') as mock_keys:
            mock_keys.return_value = [False] * 323  # All keys released
            
            # Run the game
            result = game.run_game()
            
            # Verify the result
            assert result == "game_over"
            
            # Verify pygame functions were called
            mock_pygame_init.assert_called_once()
            mock_set_mode.assert_called_once_with((800, 600))
            mock_pygame_quit.assert_called_once()