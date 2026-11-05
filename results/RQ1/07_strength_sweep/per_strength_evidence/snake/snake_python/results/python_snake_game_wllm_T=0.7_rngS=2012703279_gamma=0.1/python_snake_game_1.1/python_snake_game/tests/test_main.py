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
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial position and direction
    assert snake.head == initial_position
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Start moving right
    
    # Verify segments
    positions = snake.get_positions()
    assert len(positions) == 1
    assert positions[0] == initial_position


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify attributes
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify food position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify attributes
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake can move correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store initial head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head moved in current direction (right by default)
    expected_new_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_new_head
    
    # Verify length remains the same
    assert snake.length == 1


def test_snake_growth():
    """Test that the Snake can grow correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store initial length
    original_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == original_length + 1
    
    # Verify the new segment is at the tail position
    tail = snake.get_positions()[-1]
    assert tail == initial_position


def test_food_generation():
    """Test that Food can generate new positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify new position was generated (may be the same due to randomness,
    # but at least it's a valid position)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test food collision
    snake_head = (40, 40)
    food_position = (40, 40)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test non-collision
    food_position = (60, 60)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test wall collision - inside boundaries
    snake_head = (100, 100)
    assert collision.check_wall_collision(snake_head) is False
    
    # Test wall collision - outside boundaries
    snake_head = (-10, 100)
    assert collision.check_wall_collision(snake_head) is True
    
    snake_head = (100, -10)
    assert collision.check_wall_collision(snake_head) is True
    
    snake_head = (800, 100)
    assert collision.check_wall_collision(snake_head) is True
    
    snake_head = (100, 600)
    assert collision.check_wall_collision(snake_head) is True


def test_game_over_conditions():
    """Test that Game correctly detects game over conditions."""
    game = Game()
    
    # Test wall collision
    # We need to manually set up a situation where snake hits wall
    # This requires mocking some internal behavior
    with patch.object(game.snake, 'head', (800, 300)):  # Right boundary
        with patch.object(game.collision, 'check_wall_collision', return_value=True):
            # Manually update to trigger collision check
            game._update()
            assert game.is_game_over() is True
    
    # Reset game state
    game = Game()
    
    # Test self collision
    # This requires more complex mocking since it depends on snake segments
    # For now, just verify the method exists and can be called
    assert hasattr(game.collision, 'check_self_collision')


def test_runtime_wiring():
    """Test basic runtime wiring by importing and creating instances."""
    # Test that all modules can be imported and instantiated
    try:
        game = Game()
        snake = Snake((100, 100))
        food = Food(40, 30)
        collision = Collision(40, 30)
        
        # All should be successfully created
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
    except Exception as e:
        pytest.fail(f"Failed to create game components: {e}")


def test_protocol_compliance():
    """Test that the implementation follows the protocol specification."""
    # Verify that all required classes exist and have expected methods
    assert hasattr(Game, '__init__')
    assert hasattr(Game, 'run_game')
    assert hasattr(Game, '_handle_keydown')
    assert hasattr(Game, '_update')
    assert hasattr(Game, '_render')
    
    assert hasattr(Snake, '__init__')
    assert hasattr(Snake, 'move')
    assert hasattr(Snake, 'grow')
    assert hasattr(Snake, 'change_direction')
    
    assert hasattr(Food, '__init__')
    assert hasattr(Food, 'generate_food')
    
    assert hasattr(Collision, '__init__')
    assert hasattr(Collision, 'check_collision')
    assert hasattr(Collision, 'check_wall_collision')
    assert hasattr(Collision, 'check_self_collision')
    
    # Verify that the main entry point can be imported
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        pytest.fail("Main entry point cannot be imported")