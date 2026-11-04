"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert len(snake.segments) > 0


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Collision is a static class, so no explicit initialization needed
    assert Collision is not None


def test_game_run():
    """Test that the game can run without errors."""
    game = Game()
    result = game.run_game()
    assert result == "success"


def test_snake_move():
    """Test that the snake can move successfully."""
    snake = Snake()
    initial_segments = snake.segments[:]
    result = snake.move()
    assert result == "success"
    # After moving, the head should have changed
    assert snake.segments != initial_segments


def test_snake_grow():
    """Test that the snake can grow successfully."""
    snake = Snake()
    initial_length = len(snake.segments)
    result = snake.grow()
    assert result == "success"
    # After growing, the length should have increased
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated successfully."""
    food = Food()
    initial_position = food.position
    result = food.generate_food()
    assert result == "success"
    # Position should have changed after generation
    assert food.position != initial_position


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a simple scenario where snake head is at food position
    snake = Snake([(5, 5)])  # Snake head at (5, 5)
    food = Food()
    food._position = (5, 5)  # Place food at same position
    
    # Check collision - should return True since head touches food
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_game_reset():
    """Test that the game can be reset properly."""
    game = Game()
    # Modify some game state
    game._score = 10
    game._game_over = True
    
    result = game.reset_game()
    assert result == "success"
    assert game.score == 0
    assert game.game_over is False
    # Snake and food should be reinitialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_direction_change():
    """Test that the snake direction can be changed successfully."""
    snake = Snake()
    initial_direction = snake._direction
    result = snake.change_direction((-1, 0))  # Change to left
    assert result == "success"
    # Direction should have changed
    assert snake._direction != initial_direction


def test_snake_self_collision():
    """Test that snake self-collision is detected correctly."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (6, 5), (7, 5), (7, 6)])  # Snake body
    snake._direction = (0, 1)  # Moving down
    snake.move()  # This should cause self-collision because head goes to (7, 6) which is already occupied
    
    # We need to create a new snake for this test to avoid modifying existing state
    snake2 = Snake([(5, 5), (6, 5), (7, 5)])
    snake2._direction = (1, 0)  # Moving right
    snake2.move()  # Head moves to (6, 5) which is the second segment
    # This should trigger self-collision
    
    # Create a proper test case for self-collision
    snake3 = Snake([(5, 5), (5, 6), (5, 7)])
    snake3._direction = (0, -1)  # Moving up
    snake3.move()  # Head moves to (5, 4) - no collision yet
    
    # But if we manually set the head to overlap with another segment
    snake3._segments[0] = snake3._segments[1]  # Make head overlap with body
    
    # Now check for collision
    food = Food()
    collision_result = Collision.check_collision(snake3, food)
    assert collision_result is True