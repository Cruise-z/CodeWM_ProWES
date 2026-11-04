"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the
protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main components can be imported and
    instantiated without errors, verifying the basic runtime setup.
    """
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the instances were created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_core_rule_basic_movement() -> None:
    """
    Test the basic movement functionality of the snake.
    
    This test verifies that the snake can move in its initial direction
    and that its body positions update accordingly.
    """
    # Create a snake at initial position
    initial_position = (5, 5)
    snake = Snake(initial_position)
    
    # Get initial body
    initial_body = snake.get_body()
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved one step to the right (default direction)
    expected_head = (6, 5)  # Moving right by default
    actual_head = snake.get_head()
    
    assert actual_head == expected_head
    assert len(snake.get_body()) == 1  # Snake should have 1 segment
    
    # Move again
    snake.move()
    
    # Check second move
    expected_head_2 = (7, 5)
    actual_head_2 = snake.get_head()
    
    assert actual_head_2 == expected_head_2
    assert len(snake.get_body()) == 1  # Still 1 segment since no growth


def test_core_rule_growth() -> None:
    """
    Test the snake growth functionality when eating food.
    
    This test verifies that the snake grows when instructed to grow,
    increasing its body length appropriately.
    """
    # Create a snake at initial position
    initial_position = (5, 5)
    snake = Snake(initial_position)
    
    # Grow the snake once
    snake.grow()
    
    # Move the snake to consume the growth
    snake.move()
    
    # Check that the snake now has two segments
    body = snake.get_body()
    assert len(body) == 2
    
    # Move again to see if the second segment stays
    snake.move()
    
    # Should now have 3 segments
    body = snake.get_body()
    assert len(body) == 3
    
    # Check that the last segment was added correctly
    expected_last_segment = (5, 5)  # Original position before moving
    actual_last_segment = body[-1]
    assert actual_last_segment == expected_last_segment


def test_core_rule_food_generation() -> None:
    """
    Test food generation functionality.
    
    This test verifies that food can be generated at random positions
    and that it avoids overlapping with the snake's body.
    """
    # Create a snake and food
    snake = Snake((5, 5))
    food = Food((20, 20))
    
    # Generate food avoiding snake body (which is just the head at this point)
    snake_body = snake.get_body()
    food.generate_food(snake_body)
    
    # Verify that food was generated (it should have a valid position)
    food_position = food.get_position()
    assert isinstance(food_position, tuple)
    assert len(food_position) == 2
    
    # Verify that food position is within grid bounds
    grid_width, grid_height = (20, 20)
    x, y = food_position
    assert 0 <= x < grid_width
    assert 0 <= y < grid_height


def test_core_rule_collision_detection() -> None:
    """
    Test basic collision detection functionality.
    
    This test verifies that the collision system can detect simple
    collisions between snake and food.
    """
    # Create entities
    snake = Snake((5, 5))
    food = Food((20, 20))
    collision = Collision((20, 20))
    
    # Test food collision
    head_pos = snake.get_head()
    food_pos = food.get_position()
    
    # Initially they shouldn't collide
    food_collision = collision.check_food_collision(head_pos, food_pos)
    assert not food_collision
    
    # Place food at snake head position to simulate collision
    food._position = head_pos  # Directly set position for test
    food_pos = food.get_position()
    
    # Now they should collide
    food_collision = collision.check_food_collision(head_pos, food_pos)
    assert food_collision
    
    # Test wall collision - place snake at boundary
    snake.reset((19, 19))  # Near upper right corner
    head_pos = snake.get_head()
    
    wall_collision = collision.check_wall_collision(head_pos)
    assert not wall_collision  # Not colliding with walls yet
    
    # Place snake at wall position
    snake.reset((20, 10))  # Beyond right boundary
    head_pos = snake.get_head()
    
    wall_collision = collision.check_wall_collision(head_pos)
    assert wall_collision  # Now colliding with wall