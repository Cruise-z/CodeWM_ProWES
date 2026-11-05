"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized properly.
    
    This test ensures that all required components are correctly set up
    when creating a new Game instance.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game is not None
    assert isinstance(game, Game)
    
    # Verify that the snake component exists
    assert hasattr(game, '_snake')
    assert isinstance(game._snake, Snake)
    
    # Verify that the food component exists
    assert hasattr(game, '_food')
    assert isinstance(game._food, Food)
    
    # Verify that the collision component exists
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert not game._game_over
    assert game._score == 0


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and that its segments are updated correctly.
    """
    # Create a snake at initial position
    snake = Snake((100, 100))
    
    # Store initial segments
    initial_segments = snake.segments
    
    # Move the snake
    snake.move()
    
    # Verify that segments have changed
    assert len(snake.segments) == len(initial_segments)
    
    # Verify that the snake moved right by default
    expected_head = (110, 100)  # 100 + 10 (cell size)
    assert snake.head == expected_head


def test_food_generation():
    """
    Test food generation functionality.
    
    This test ensures that food can be generated at valid positions
    and that the food state is managed correctly.
    """
    # Create food with specific board dimensions
    food = Food(800, 600, 10)
    
    # Initially, food should be marked as eaten
    assert food.is_eaten
    
    # Generate new food
    food.generate_food()
    
    # After generation, food should not be eaten
    assert not food.is_eaten
    
    # Food position should be valid (within board bounds)
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 10 == 0  # Position should align to grid
    assert pos[1] % 10 == 0  # Position should align to grid
    assert 0 <= pos[0] < 800  # Within board width
    assert 0 <= pos[1] < 600  # Within board height


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that collision detection works for basic scenarios.
    """
    # Create collision detector with standard board dimensions
    collision = Collision(800, 600, 10)
    
    # Create a snake at the top-left corner
    snake = Snake((0, 0))
    
    # Create food at the same position
    food = Food(800, 600, 10)
    food._position = (0, 0)
    food._is_eaten = False
    
    # Test wall collision - snake head at boundary
    wall_collision = collision.check_wall_collision((800, 300))  # Right boundary
    assert wall_collision
    
    # Test self collision - snake with just head (no self collision)
    self_collision = collision.check_self_collision(snake)
    assert not self_collision
    
    # Test food collision - snake head at food position
    food_collision = collision.check_food_collision(snake, food)
    assert food_collision


def test_game_reset():
    """
    Test that the game can be reset to its initial state.
    
    This test ensures that all game components are properly reset
    when the reset_game method is called.
    """
    # Create a game instance
    game = Game()
    
    # Modify game state
    game._score = 50
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    # Verify that game state is reset
    assert not game._game_over
    assert game._score == 0
    
    # Verify that components are reset
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify that food is reset to eaten state
    assert game._food.is_eaten