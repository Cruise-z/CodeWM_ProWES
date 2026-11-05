"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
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
    
    # Verify that all components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify the snake moved correctly (should move right by default)
    expected_x = initial_head[0] + 20  # segment_size = 20
    expected_y = initial_head[1]
    
    assert snake.head == (expected_x, expected_y)


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Create a food instance
    food = Food(grid_size=(20, 15), segment_size=20)
    
    # Generate food and verify it has a valid position
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Positions should be different after regeneration
    assert original_position != new_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision(grid_size=(20, 15), segment_size=20)
    
    # Test food collision
    head_pos = (40, 40)
    food_pos = (40, 40)
    
    result = collision.check_food_collision(head_pos, food_pos)
    assert result is True
    
    # Test wall collision (outside bounds)
    head_pos = (-10, 40)
    boundaries = (800, 600)
    
    result = collision.check_wall_collision(head_pos, boundaries)
    assert result is True
    
    # Test self collision (head colliding with body)
    head_pos = (40, 40)
    segments = [(40, 40), (20, 40), (0, 40)]  # Head at position (40, 40)
    
    result = collision.check_self_collision(head_pos, segments)
    assert result is True


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and executed."""
    # This test verifies that the basic imports work correctly
    # and that we can instantiate and use the main components
    
    # Import and create instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they are all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that we can call basic methods without errors
    # (This checks that method signatures match the design)
    snake.move()
    snake.grow()
    snake.change_direction((0, 1))
    
    food.generate_food()
    
    # Test collision checking
    result = collision.check_collision(
        snake.head,
        food.get_position(),
        snake.get_segments(),
        (800, 600)
    )
    
    # Result should be a dict with expected keys
    assert isinstance(result, dict)
    assert "food_eaten" in result
    assert "wall_collision" in result
    assert "self_collision" in result