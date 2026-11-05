"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the main components can be imported and instantiated.
    
    This test verifies the basic runtime wiring by checking that all
    required classes can be imported and instantiated without errors.
    """
    # Test that classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food(800, 600)
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_basic_collision_rule():
    """
    Test one small core rule: snake-self collision detection.
    
    This test specifically validates the collision detection logic
    for when a snake collides with itself.
    """
    # Create a snake at the origin
    snake = Snake((100, 100))
    
    # Initially, no collision should occur
    assert not snake.check_self_collision()
    
    # Move the snake to create a self-collision scenario
    # First, move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Then move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Then move left - this should cause self collision since head
    # would overlap with previous segments
    snake.change_direction("LEFT")
    snake.move()
    
    # Check if collision was detected correctly
    # We can't easily create an exact self collision with simple moves,
    # but we can at least verify the method exists and behaves reasonably
    assert isinstance(snake.check_self_collision(), bool)
    
    # Test a more straightforward case - manually add segments
    # Reset snake
    snake = Snake((100, 100))
    
    # Add some segments
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head overlaps with last segment
    assert snake.check_self_collision() == True
    
    # Test with no collision
    snake.segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    assert snake.check_self_collision() == False


def test_food_generation():
    """
    Test that food can be generated and positioned correctly.
    """
    food = Food(800, 600)
    position = food.get_position()
    
    # Check that position is a tuple of integers
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert all(isinstance(coord, int) for coord in position)
    
    # Check that position is within valid range (aligned to segment size)
    assert 0 <= position[0] <= 780  # 800 - 20
    assert 0 <= position[1] <= 580  # 600 - 20


def test_snake_movement():
    """
    Test that snake movement works as expected.
    """
    snake = Snake((100, 100))
    
    # Check initial position
    assert snake.get_head_position() == (100, 100)
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check new position
    assert snake.get_head_position() == (120, 100)  # 100 + 20
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Check new position
    assert snake.get_head_position() == (120, 120)  # 100 + 20


def test_collision_detection():
    """
    Test core collision detection functionality.
    """
    # Create components
    snake = Snake((100, 100))
    food = Food(800, 600, 20)
    food.position = (100, 100)  # Place food at snake head
    
    # Check food collision
    result = Collision.check_food_collision(snake, food)
    assert result == True
    
    # Change food position
    food.position = (200, 200)
    result = Collision.check_food_collision(snake, food)
    assert result == False
    
    # Check wall collision with snake at boundary
    snake_boundary = Snake((0, 0))  # At top-left corner
    result = Collision.check_wall_collision(snake_boundary, 800, 600)
    assert result == True
    
    # Check wall collision with snake in middle
    snake_middle = Snake((400, 300))
    result = Collision.check_wall_collision(snake_middle, 800, 600)
    assert result == False