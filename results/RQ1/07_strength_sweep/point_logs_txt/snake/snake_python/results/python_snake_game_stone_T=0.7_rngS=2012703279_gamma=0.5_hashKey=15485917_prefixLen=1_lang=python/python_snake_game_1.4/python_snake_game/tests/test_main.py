"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game(800, 600)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_size == (800, 600)
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    assert snake.head == initial_pos
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    grid_size = (800, 600)
    food = Food(grid_size, 20)
    
    assert food.grid_size == grid_size
    assert food.segment_size == 20
    # Food position should be within grid boundaries
    pos = food.get_position()
    assert 0 <= pos[0] < grid_size[0]
    assert 0 <= pos[1] < grid_size[1]


def test_collision_detection():
    """Test the core collision detection logic."""
    # Test wall collision
    snake = Snake((0, 0), 20)
    grid_size = (800, 600)
    
    # Snake at boundary should collide with wall
    assert Collision.check_wall_collision(snake, grid_size) is True
    
    # Move snake inside bounds
    snake = Snake((100, 100), 20)
    assert Collision.check_wall_collision(snake, grid_size) is False
    
    # Test self collision
    snake = Snake((100, 100), 20)
    snake.grow()  # This creates a snake with two segments at same position
    assert Collision.check_self_collision(snake) is True
    
    # Test food collision
    snake = Snake((100, 100), 20)
    food = Food((800, 600), 20)
    food.position = (100, 100)  # Place food at snake head
    
    assert Collision.check_food_collision(snake, food) is True


def test_game_loop_integration():
    """Test the integration of core game components."""
    # This test verifies that the core modules can work together
    # without throwing exceptions when instantiated
    
    # Setup basic game components
    game = Game(800, 600)
    snake = Snake((400, 300), 20)
    food = Food((800, 600), 20)
    
    # Verify they can be created without errors
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    
    # Verify basic operations work
    assert snake.head == (400, 300)
    assert food.get_position()[0] % 20 == 0  # Position should be grid-aligned
    
    # Test collision detection methods
    assert Collision.check_wall_collision(snake, (800, 600)) is False
    assert Collision.check_self_collision(snake) is False
    
    # Test snake movement (should not raise exception)
    original_length = snake.length
    snake.move()
    assert snake.length == original_length  # Length should stay same unless growing
    
    # Test snake growth
    snake.grow()
    assert snake.length == original_length + 1


def test_runtime_wiring():
    """Test that the basic runtime setup works correctly."""
    # This test ensures that importing and instantiating the core modules works
    try:
        # These imports should not raise ImportError
        from python_snake_game import Game, Snake, Food, Collision
        
        # These instantiations should not raise exceptions
        game = Game()
        snake = Snake((100, 100))
        food = Food((800, 600))
        collision = Collision()
        
        # Basic functionality should work
        assert game.screen_width == 800
        assert snake.head == (100, 100)
        assert food.get_position()[0] % 20 == 0
        assert hasattr(collision, '__class__')
        
        # No exceptions should have been raised
        assert True  # If we reach here, all tests passed
        
    except Exception as e:
        # If any exception occurs, the test fails
        raise AssertionError(f"Runtime wiring test failed: {str(e)}")


def test_headless_functionality():
    """Test that core logic works without GUI dependencies."""
    # This test ensures that core game logic functions without pygame
    snake = Snake((100, 100), 20)
    food = Food((800, 600), 20)
    
    # Test snake movement logic
    original_head = snake.head
    snake.move()
    assert snake.head != original_head  # Head should have moved
    
    # Test direction change
    original_direction = snake.direction
    snake.change_direction((-1, 0))  # Change to left
    assert snake.direction != original_direction  # Direction should have changed
    
    # Test snake growth
    original_length = snake.length
    snake.grow()
    assert snake.length == original_length + 1
    
    # Test food generation doesn't cause issues
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    assert old_position != new_position  # Should have generated new position
    
    # Test collision detection logic
    assert Collision.check_wall_collision(snake, (800, 600)) is False
    assert Collision.check_self_collision(snake) is False
    assert Collision.check_food_collision(snake, food) is False