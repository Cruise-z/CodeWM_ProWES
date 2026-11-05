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


def test_game_import():
    """Test that the Game class can be imported successfully."""
    assert Game is not None


def test_snake_import():
    """Test that the Snake class can be imported successfully."""
    assert Snake is not None


def test_food_import():
    """Test that the Food class can be imported successfully."""
    assert Food is not None


def test_collision_import():
    """Test that the Collision class can be imported successfully."""
    assert Collision is not None


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake()
    assert snake is not None
    assert snake.head == (100, 100)
    assert snake.direction == "RIGHT"
    assert len(snake.segments) == 1


def test_food_initialization():
    """Test that Food can be initialized with default parameters."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_is_eaten')
    assert not food.is_eaten


def test_collision_initialization():
    """Test that Collision can be initialized with default parameters."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')
    assert hasattr(collision, '_cell_size')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100))
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved according to direction
    expected_x = initial_head[0] + 10  # RIGHT direction moves 10 pixels right
    expected_y = initial_head[1]
    
    assert snake.head == (expected_x, expected_y)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100))
    initial_segments = snake.segments
    
    # Grow the snake
    snake.grow()
    
    # Move to see growth effect
    snake.move()
    
    # Should have one more segment
    assert len(snake.segments) == len(initial_segments) + 1


def test_food_generation():
    """Test food generation functionality."""
    food = Food(grid_width=640, grid_height=480, cell_size=10)
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should change
    assert food.position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(grid_width=640, grid_height=480, cell_size=10)
    
    # Create a snake at the edge to test wall collision
    snake = Snake(initial_position=(0, 0))
    
    # Test wall collision (should be True for left edge)
    wall_collision = collision.check_wall_collision(snake)
    assert wall_collision is True
    
    # Test self collision (should be False initially)
    self_collision = collision.check_self_collision(snake)
    assert self_collision is False


def test_game_loop_integration():
    """Test basic integration of game components in a simple scenario."""
    # Mock pygame to avoid GUI dependencies
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):

        game = Game(screen_width=640, screen_height=480, cell_size=10)
        
        # Verify game components were created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify initial game state
        assert game.score == 0
        assert game._game_over is False
        
        # Test that we can call methods without errors
        # This doesn't test full game logic but validates basic structure
        assert hasattr(game, 'run_game')
        assert hasattr(game, 'score')
        
        # Test that we can access properties
        assert game.score == 0