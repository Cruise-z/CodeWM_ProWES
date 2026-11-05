"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It ensures that the game components
can be imported and instantiated correctly, and that basic game functionality works.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """
    Test that all core game components can be imported and instantiated.
    
    This test verifies the basic runtime wiring by ensuring that all
    required classes can be imported and created without errors.
    """
    # Test importing and instantiating Game
    game = Game()
    
    # Test importing and instantiating Snake
    snake = Snake()
    
    # Test importing and instantiating Food
    food = Food()
    
    # Test importing and instantiating Collision
    collision = Collision()
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test focuses on one small core rule: snake movement and position tracking.
    """
    # Create a snake at initial position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial position
    assert snake.head == initial_position
    
    # Move the snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify new position after moving right
    expected_position = (110, 100)
    assert snake.head == expected_position
    
    # Move the snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify new position after moving down
    expected_position = (110, 110)
    assert snake.head == expected_position


def test_food_generation():
    """
    Test basic food generation functionality.
    
    This test verifies that food can be generated at random positions
    within the game grid boundaries.
    """
    # Create food instance
    food = Food()
    
    # Verify initial state
    assert food.is_eaten == True
    
    # Generate new food
    food.generate_food()
    
    # Verify food is no longer marked as eaten
    assert food.is_eaten == False
    
    # Verify food position is within valid range
    position = food.position
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] % 10 == 0  # Position should align to grid
    assert position[1] % 10 == 0  # Position should align to grid


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test focuses on one small core rule: collision detection between
    snake and boundaries.
    """
    # Create collision detector
    collision = Collision()
    
    # Create snake at boundary position
    boundary_snake = Snake((0, 0))  # At top-left corner
    
    # Test collision with boundaries
    assert collision.check_collision_with_boundaries(boundary_snake) == True
    
    # Create snake inside boundaries
    inside_snake = Snake((100, 100))
    
    # Test no collision with boundaries
    assert collision.check_collision_with_boundaries(inside_snake) == False


def test_game_initialization():
    """
    Test that the game initializes properly with correct components.
    
    This test verifies that the Game class properly initializes all its components
    and sets up the basic game state.
    """
    # Create game instance
    game = Game()
    
    # Verify game components were initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    
    # Verify initial game state
    assert game._score == 0
    assert game._game_over == False
    
    # Verify that components are the correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)