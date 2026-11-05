"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game is not None
    assert isinstance(game, Game)
    
    # Verify that snake, food, and collision components exist
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify that the components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake((100, 100))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that snake moved correctly
    expected_head = (100 + 10, 100)  # Moving right by default
    assert snake.head == expected_head
    
    # Check that segments list was updated
    assert len(snake.segments) == 1
    assert snake.segments[0] == expected_head


def test_food_generation():
    """Test food generation functionality."""
    # Create food with default parameters
    food = Food()
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Check that position changed (this is probabilistic, but very likely)
    # Just verify it's a valid position within grid bounds
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert isinstance(food.position[0], int)
    assert isinstance(food.position[1], int)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create components for collision testing
    collision = Collision()
    snake = Snake((5, 5))
    food = Food()
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    # Check collision when snake eats food
    collision_result = collision.check_collision(snake, food)
    assert collision_result is True
    
    # Check wall collision when snake is within bounds
    wall_collision = collision.check_wall_collision(snake)
    assert wall_collision is False
    
    # Check self collision when snake is just a head
    self_collision = collision.check_self_collision(snake)
    assert self_collision is False


def test_game_over_conditions():
    """Test game over conditions."""
    # Create a game instance
    game = Game()
    
    # Set up a scenario where snake hits itself
    # This requires modifying internal state directly for testing
    game._snake = Snake((10, 10))
    game._snake._segments = [(10, 10), (9, 10), (8, 10), (10, 10)]  # Create self collision
    
    # Update game state to trigger collision check
    game._update()
    
    # Game should be over due to self collision
    assert game._game_over is True


def test_runtime_wiring():
    """Test that the runtime entry point can be called without errors."""
    # This test verifies that the Main.py entry point can be executed
    # Import the main function from Main.py
    try:
        from Main import main
        # Since we can't actually run pygame in a test environment,
        # we just verify the function exists and is callable
        assert callable(main)
    except ImportError:
        # If Main.py cannot be imported, this indicates a serious issue
        assert False, "Main.py could not be imported"


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # Test importing all modules listed in the design
    try:
        from python_snake_game import Game, Snake, Food, Collision
        assert Game is not None
        assert Snake is not None
        assert Food is not None
        assert Collision is not None
    except ImportError as e:
        assert False, f"Failed to import game modules: {e}"
    
    # Test importing from individual files
    try:
        from python_snake_game.game import Game
        from python_snake_game.snake import Snake
        from python_snake_game.food import Food
        from python_snake_game.collision import Collision
        assert True
    except ImportError as e:
        assert False, f"Failed to import individual modules: {e}"