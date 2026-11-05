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
    
    # Verify that snake component exists and is of correct type
    assert hasattr(game, '_snake')
    assert isinstance(game._snake, Snake)
    
    # Verify that food component exists and is of correct type
    assert hasattr(game, '_food')
    assert isinstance(game._food, Food)
    
    # Verify that collision component exists and is of correct type
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    # Verify that initial game state is correct
    assert not game._game_over
    assert game._score == 0


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test checks that the snake can move in different directions
    and that its segments update correctly.
    """
    # Create a snake at initial position
    snake = Snake((100, 100))
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify new position
    assert snake.head == (110, 100)
    assert len(snake.segments) == 1
    
    # Move snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify new position
    assert snake.head == (110, 110)
    assert len(snake.segments) == 1
    
    # Move snake left
    snake.change_direction("LEFT")
    snake.move()
    
    # Verify new position
    assert snake.head == (100, 110)
    assert len(snake.segments) == 1
    
    # Move snake up
    snake.change_direction("UP")
    snake.move()
    
    # Verify new position
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1


def test_food_generation():
    """
    Test food generation functionality.
    
    This test ensures that food can be generated at random positions
    and that the food state is managed correctly.
    """
    # Create food with specific board dimensions
    food = Food(800, 600)
    
    # Verify initial state
    assert food.is_eaten is True
    
    # Generate food
    food.generate_food()
    
    # Verify food is no longer marked as eaten
    assert food.is_eaten is False
    
    # Verify food has a valid position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert isinstance(pos[0], int)
    assert isinstance(pos[1], int)
    
    # Consume the food
    food.consume()
    
    # Verify food is now eaten
    assert food.is_eaten is True
    
    # Reset food
    food.reset()
    
    # Verify food is eaten again after reset
    assert food.is_eaten is True


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test checks that collision detection works for walls, self, and food.
    """
    # Create collision detector with specific board dimensions
    collision = Collision(800, 600)
    
    # Create a snake for testing
    snake = Snake((100, 100))
    
    # Create food for testing
    food = Food(800, 600)
    food._position = (100, 100)  # Place food where snake head is
    food._is_eaten = False
    
    # Test wall collision - snake head at boundary
    head_pos = (0, 100)  # At left boundary
    assert collision.check_wall_collision(head_pos) is True
    
    head_pos = (800, 100)  # Beyond right boundary
    assert collision.check_wall_collision(head_pos) is True
    
    head_pos = (100, 0)  # At top boundary
    assert collision.check_wall_collision(head_pos) is True
    
    head_pos = (100, 600)  # Beyond bottom boundary
    assert collision.check_wall_collision(head_pos) is True
    
    # Test wall collision - snake head inside boundaries
    head_pos = (100, 100)  # Inside boundaries
    assert collision.check_wall_collision(head_pos) is False
    
    # Test self collision - snake with no segments
    snake._segments = []
    assert collision.check_self_collision(snake) is False
    
    # Test self collision - snake with one segment
    snake._segments = [(100, 100)]
    assert collision.check_self_collision(snake) is False
    
    # Test self collision - snake with two segments, head doesn't collide with body
    snake._segments = [(100, 100), (90, 100)]
    assert collision.check_self_collision(snake) is False
    
    # Test self collision - snake with two segments, head collides with body
    snake._segments = [(100, 100), (100, 100)]
    assert collision.check_self_collision(snake) is True
    
    # Test food collision - food eaten
    assert collision.check_food_collision(snake, food) is False
    
    # Test food collision - food not eaten and snake head at food position
    food._is_eaten = False
    assert collision.check_food_collision(snake, food) is True


def test_game_reset():
    """
    Test that the game can be reset to initial state.
    
    This test ensures that all game components are properly reset
    when the reset_game method is called.
    """
    # Create a game instance
    game = Game()
    
    # Modify game state
    game._snake.change_direction("RIGHT")
    game._snake.move()
    game._score = 50
    
    # Reset the game
    game.reset_game()
    
    # Verify that game state is reset
    assert not game._game_over
    assert game._score == 0
    
    # Verify that snake is reset to initial state
    assert game._snake.head == (100, 100)
    assert game._snake._direction == "RIGHT"
    
    # Verify that food is reset
    assert game._food.is_eaten is True
    
    # Verify that a new food is generated
    game._food.generate_food()
    assert game._food.is_eaten is False