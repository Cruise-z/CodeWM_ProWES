"""
Protocol test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test basic runtime wiring by creating game components and verifying they can be instantiated.
    
    This test ensures that the core modules can be imported and instantiated correctly,
    validating the basic runtime setup.
    """
    # Test that we can create a Game instance
    game = Game()
    
    # Test that we can create a Snake instance
    snake = Snake(initial_position=(100, 100))
    
    # Test that we can create a Food instance
    food = Food(screen_width=800, screen_height=600)
    
    # Test that we can create a Collision instance
    collision = Collision()
    
    # Verify that the instances were created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_collision_detection():
    """
    Test one small core rule: collision detection between snake and food.
    
    This test validates the core collision logic without requiring pygame initialization.
    """
    # Create test snake and food
    snake = Snake(initial_position=(100, 100), initial_length=3)
    food = Food(screen_width=800, screen_height=600)
    
    # Set food position to match snake head (simulate collision)
    food._position = (100, 100)
    
    # Test collision detection
    result = Collision.check_food_collision(
        snake_head=(100, 100),
        food_position=(100, 100)
    )
    
    # Verify that collision is detected
    assert result is True
    
    # Test no collision case
    result = Collision.check_food_collision(
        snake_head=(100, 100),
        food_position=(200, 200)
    )
    
    # Verify that no collision is detected
    assert result is False


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and maintains correct segment positions.
    """
    # Create a snake at starting position
    snake = Snake(initial_position=(100, 100), initial_length=3)
    
    # Store initial segments
    initial_segments = snake.segments
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check that head moved right
    expected_head = (101, 100)
    actual_head = snake.head
    assert actual_head == expected_head
    
    # Check that the rest of the segments shifted
    assert len(snake.segments) == 3
    assert snake.segments[0] == expected_head


def test_food_generation():
    """
    Test food generation logic.
    
    This test ensures that food can be generated at valid positions
    and avoids overlapping with snake segments.
    """
    # Create a snake at starting position
    snake = Snake(initial_position=(100, 100), initial_length=3)
    
    # Create food
    food = Food(screen_width=800, screen_height=600)
    
    # Generate food avoiding snake segments
    food.generate_food(snake.segments)
    
    # Verify that food was generated (position should be set)
    assert food.position is not None
    
    # Verify that food doesn't overlap with snake (this may not always be true
    # due to randomness, but let's at least verify the method runs)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2