"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components were initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.running is False
    assert game.score == 0
    
    # Verify game configuration values
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == initial_position
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement - snake should have moved one segment size to the right
    expected_position = (120, 100)  # Moving right by segment size
    assert snake.get_head_position() == expected_position


def test_food_generation():
    """Test that food can be generated within valid bounds."""
    # Create food with specific grid dimensions
    grid_width = 10
    grid_height = 10
    segment_size = 20
    
    food = Food(grid_width, grid_height, segment_size)
    
    # Verify initial position is set
    assert food.get_position() is not None
    
    # Generate new food and verify it's within bounds
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Position should have changed
    assert old_position != new_position
    
    # Verify position is within grid bounds
    x, y = new_position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    grid_width = 10
    grid_height = 10
    segment_size = 20
    
    snake = Snake((20, 20), segment_size)
    food = Food(grid_width, grid_height, segment_size)
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test food collision - snake at same position as food
    # Move snake to food position
    snake.segments = [(40, 40)]  # Position matching food if food at (40, 40)
    food.position = (40, 40)
    
    # Verify collision detected
    assert collision.check_collision(snake, food) is True
    
    # Test boundary collision - snake head outside boundaries
    snake.segments = [(-10, 20)]  # Head outside left boundary
    assert collision.check_boundary_collision(snake) is True
    
    # Test self collision - snake head overlapping with body
    snake.segments = [(40, 40), (20, 40), (40, 40)]  # Head overlaps with body
    assert collision.check_self_collision(snake) is True


def test_runtime_wiring():
    """Test basic runtime wiring - ensure modules can be imported and used together."""
    # Import all necessary components
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Create instances of all components
    game = Game()
    snake = Snake((100, 100))
    food = Food(20, 20)
    collision = Collision(20, 20)
    
    # Verify they're all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test that we can call methods on them
    head_pos = snake.get_head_position()
    assert head_pos == (100, 100)
    
    food_pos = food.get_position()
    assert food_pos is not None
    
    # Test that we can create a game with custom parameters
    custom_game = Game(screen_width=600, screen_height=400, grid_width=30, grid_height=20)
    assert custom_game.screen_width == 600
    assert custom_game.screen_height == 400
    assert custom_game.grid_width == 30
    assert custom_game.grid_height == 20