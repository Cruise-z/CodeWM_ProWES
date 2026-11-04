"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It ensures that the game components
can be imported and instantiated correctly, and that basic functionality works.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """
    Test that the Game class can be imported and instantiated without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance with default dimensions
    game = Game()
    
    # Verify that the game object was created successfully
    assert game is not None
    assert isinstance(game, Game)


def test_snake_import_and_instantiation():
    """
    Test that the Snake class can be imported and instantiated without errors.
    
    This verifies the basic runtime wiring of the snake component.
    """
    # Create a snake instance with default parameters
    snake = Snake(initial_position=(10, 10))
    
    # Verify that the snake object was created successfully
    assert snake is not None
    assert isinstance(snake, Snake)
    
    # Verify initial snake properties
    assert snake.get_length() == 3
    segments = snake.get_segments()
    assert len(segments) == 3
    assert segments[0] == (10, 10)  # Head position


def test_food_import_and_instantiation():
    """
    Test that the Food class can be imported and instantiated without errors.
    
    This verifies the basic runtime wiring of the food component.
    """
    # Create a food instance with specific board dimensions
    food = Food(board_width=20, board_height=15)
    
    # Verify that the food object was created successfully
    assert food is not None
    assert isinstance(food, Food)
    
    # Verify initial food properties
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Verify that food is initially marked as eaten
    assert food.is_eaten() is True


def test_collision_import_and_instantiation():
    """
    Test that the Collision class can be imported and instantiated without errors.
    
    This verifies the basic runtime wiring of the collision component.
    """
    # Create a collision detector with specific board dimensions
    collision = Collision(board_width=20, board_height=15)
    
    # Verify that the collision object was created successfully
    assert collision is not None
    assert isinstance(collision, Collision)


def test_basic_game_functionality():
    """
    Test one small core rule: snake movement and direction change.
    
    This test verifies that basic snake functionality works as expected.
    """
    # Create a snake instance
    snake = Snake(initial_position=(5, 5))
    
    # Verify initial direction is right (1, 0)
    initial_segments = snake.get_segments()
    assert initial_segments[0] == (5, 5)  # Head position
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at (6, 5) since moving right
    updated_segments = snake.get_segments()
    assert updated_segments[0] == (6, 5)
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Move again
    snake.move()
    
    # After moving up, head should be at (6, 4)
    final_segments = snake.get_segments()
    assert final_segments[0] == (6, 4)


def test_food_generation():
    """
    Test food generation functionality.
    
    This test verifies that food can be generated at different positions.
    """
    # Create a food instance
    food = Food(board_width=10, board_height=10)
    
    # Initially, food should be marked as eaten
    assert food.is_eaten() is True
    
    # Generate new food
    food.generate_food()
    
    # After generation, food should not be eaten
    assert food.is_eaten() is False
    
    # Position should be valid (within board bounds)
    position = food.get_position()
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_snake_growth():
    """
    Test snake growth functionality when eating food.
    
    This test verifies that the snake grows when the grow method is called.
    """
    # Create a snake instance
    snake = Snake(initial_position=(5, 5))
    
    # Get initial length
    initial_length = snake.get_length()
    assert initial_length == 3
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by 1
    new_length = snake.get_length()
    assert new_length == 4
    
    # Tail position should be duplicated (since we just added a segment)
    segments = snake.get_segments()
    assert segments[-1] == segments[-2]


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that collision detection works for simple scenarios.
    """
    # Create components for collision testing
    snake = Snake(initial_position=(5, 5))
    food = Food(board_width=10, board_height=10)
    
    # Create collision detector
    collision = Collision(board_width=10, board_height=10)
    
    # Initially no collision with self
    assert collision.check_collision_with_self(snake) is False
    
    # Simulate snake hitting itself by manually creating a collision
    # (This is a simplified test - full self-collision would require more complex setup)
    
    # Food collision check (should be false initially since food is eaten)
    assert collision.check_food_collision(snake, food) is False
    
    # Generate food and try collision again
    food.generate_food()
    assert collision.check_food_collision(snake, food) is False  # Still false because snake is at (5,5) and food is elsewhere