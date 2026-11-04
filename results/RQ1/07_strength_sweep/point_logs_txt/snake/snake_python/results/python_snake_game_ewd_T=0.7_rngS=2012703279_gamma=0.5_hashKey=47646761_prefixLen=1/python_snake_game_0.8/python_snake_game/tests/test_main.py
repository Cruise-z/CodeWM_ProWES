"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_importable():
    """Test that the Game class can be imported successfully."""
    assert Game is not None


def test_snake_importable():
    """Test that the Snake class can be imported successfully."""
    assert Snake is not None


def test_food_importable():
    """Test that the Food class can be imported successfully."""
    assert Food is not None


def test_collision_importable():
    """Test that the Collision class can be imported successfully."""
    assert Collision is not None


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0


def test_game_initialization_with_custom_params():
    """Test that Game can be initialized with custom parameters."""
    game = Game(screen_width=1000, screen_height=800, segment_size=15)
    assert game.screen_width == 1000
    assert game.screen_height == 800
    assert game.segment_size == 15


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake(initial_position=(100, 100))
    assert snake is not None
    assert snake.head == (100, 100)
    assert snake.length == 1
    assert snake.direction == (1, 0)


def test_snake_initialization_with_custom_params():
    """Test that Snake can be initialized with custom parameters."""
    snake = Snake(initial_position=(50, 50), segment_size=10)
    assert snake.segment_size == 10
    assert snake.head == (50, 50)


def test_food_initialization():
    """Test that Food can be initialized with default parameters."""
    food = Food(grid_size=(800, 600))
    assert food is not None
    assert food.segment_size == 20
    assert food.grid_width == 800
    assert food.grid_height == 600
    # Position should be set during initialization
    assert food.position is not None


def test_food_initialization_with_custom_params():
    """Test that Food can be initialized with custom parameters."""
    food = Food(grid_size=(1000, 800), segment_size=15)
    assert food.segment_size == 15
    assert food.grid_width == 1000
    assert food.grid_height == 800


def test_collision_initialization():
    """Test that Collision can be initialized with default parameters."""
    collision = Collision(grid_size=(800, 600))
    assert collision is not None
    assert collision.grid_width == 800
    assert collision.grid_height == 600
    assert collision.segment_size == 20


def test_collision_initialization_with_custom_params():
    """Test that Collision can be initialized with custom parameters."""
    collision = Collision(grid_size=(1000, 800), segment_size=15)
    assert collision.segment_size == 15
    assert collision.grid_width == 1000
    assert collision.grid_height == 800


def test_snake_move():
    """Test that Snake can move correctly."""
    snake = Snake(initial_position=(100, 100))
    initial_head = snake.head
    snake.move()
    # Head should have moved one segment in the current direction (right)
    assert snake.head == (120, 100)
    # Length should remain the same
    assert snake.length == 1


def test_snake_grow():
    """Test that Snake can grow correctly."""
    snake = Snake(initial_position=(100, 100))
    initial_length = snake.length
    snake.grow()
    # Length should increase by one
    assert snake.length == initial_length + 1
    # Tail should be at the same position as the previous tail
    assert snake.get_segments()[-1] == (100, 100)


def test_snake_change_direction():
    """Test that Snake can change direction correctly."""
    snake = Snake(initial_position=(100, 100))
    initial_direction = snake.direction
    snake.change_direction((0, -1))  # Up
    assert snake.direction != initial_direction
    assert snake.direction == (0, -1)


def test_snake_change_direction_prevent_180():
    """Test that Snake cannot turn 180 degrees."""
    snake = Snake(initial_position=(100, 100))
    initial_direction = snake.direction
    snake.change_direction((0, 1))  # Down (opposite of current direction)
    # Direction should remain unchanged
    assert snake.direction == initial_direction


def test_food_generate_food():
    """Test that Food can generate a new food position."""
    food = Food(grid_size=(800, 600))
    initial_position = food.position
    food.generate_food()
    # Position should be different after generation
    assert food.position != initial_position


def test_collision_check_wall_collision():
    """Test that Collision can detect wall collisions."""
    collision = Collision(grid_size=(800, 600))
    # Create a snake near the edge
    snake = Snake(initial_position=(-10, 100))
    assert collision.check_wall_collision(snake) is True
    
    # Create a snake inside the bounds
    snake = Snake(initial_position=(100, 100))
    assert collision.check_wall_collision(snake) is False


def test_collision_check_self_collision():
    """Test that Collision can detect self-collisions."""
    collision = Collision(grid_size=(800, 600))
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(100, 100))
    # Manually add a segment that will cause self-collision
    snake._segments = [(100, 100), (120, 100), (100, 100)]
    assert collision.check_self_collision(snake) is True
    
    # Create a snake that doesn't collide with itself
    snake = Snake(initial_position=(100, 100))
    snake._segments = [(100, 100), (120, 100), (140, 100)]
    assert collision.check_self_collision(snake) is False


def test_collision_check_food_collision():
    """Test that Collision can detect food collisions."""
    collision = Collision(grid_size=(800, 600))
    # Create a snake at the same position as food
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_size=(800, 600))
    food.position = (100, 100)
    assert collision.check_food_collision(snake, food) is True
    
    # Create a snake at a different position
    snake = Snake(initial_position=(200, 200))
    assert collision.check_food_collision(snake, food) is False


def test_game_integration_basic():
    """Test basic integration between game components."""
    game = Game()
    
    # Check that all components are properly instantiated
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Check that snake starts at center
    expected_start = (400, 300)
    assert game.snake.head == expected_start
    
    # Check that score starts at zero
    assert game.score == 0


def test_headless_game_functionality():
    """Test that core game functionality works without UI."""
    # Mock pygame to avoid initialization issues
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        game = Game()
        
        # Test that we can access game components
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food')
        assert hasattr(game, 'collision')
        
        # Test snake movement without rendering
        initial_head = game.snake.head
        game.snake.move()
        assert game.snake.head != initial_head
        
        # Test food generation
        initial_food_pos = game.food.get_position()
        game.food.generate_food()
        assert game.food.get_position() != initial_food_pos