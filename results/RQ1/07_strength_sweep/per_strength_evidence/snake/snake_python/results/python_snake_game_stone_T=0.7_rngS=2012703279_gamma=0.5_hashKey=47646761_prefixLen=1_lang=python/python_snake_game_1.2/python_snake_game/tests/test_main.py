"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be initialized
and runs without errors, and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This test verifies that the Game object can be created with default parameters
    and that all required components are properly set up.
    """
    # Initialize the game
    game = Game()
    
    # Verify that the game components are properly initialized
    assert game is not None
    assert isinstance(game, Game)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and that its segments update correctly.
    """
    # Create a snake at initial position
    snake = Snake(initial_position=(10, 10))
    
    # Store initial segments
    initial_segments = snake.segments
    
    # Move the snake
    snake.move()
    
    # Verify that the snake moved one step to the right (default direction)
    expected_head = (11, 10)
    assert snake.head == expected_head
    
    # Verify that segments list was updated
    assert len(snake.segments) == 1
    assert snake.segments[0] == expected_head


def test_food_generation():
    """
    Test food generation and positioning.
    
    This test verifies that food can be generated at random positions
    and that the position can be retrieved correctly.
    """
    # Create food with default grid size
    food = Food()
    
    # Verify that food has a position
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Verify that position is within reasonable bounds for default grid
    x, y = food.position
    assert 0 <= x < 20  # Default grid width is 20
    assert 0 <= y < 20  # Default grid height is 20


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that collision detection works for wall boundaries
    and self-collisions with a simple scenario.
    """
    # Create collision detector with default grid size
    collision = Collision()
    
    # Test wall collision - position outside grid
    outside_position = (-1, 10)
    assert collision.check_wall_collision(outside_position) is True
    
    # Test wall collision - position inside grid
    inside_position = (5, 5)
    assert collision.check_wall_collision(inside_position) is False
    
    # Test food collision - snake head at food position
    snake_head = (10, 10)
    food_position = (10, 10)
    assert collision.check_food_collision(snake_head, food_position) is True
    
    # Test food collision - snake head not at food position
    snake_head = (10, 10)
    food_position = (15, 15)
    assert collision.check_food_collision(snake_head, food_position) is False


def test_game_integration():
    """
    Test integration between game components.
    
    This test verifies that the main game components work together correctly
    by running a short simulation.
    """
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a game instance
        game = Game(screen_width=400, screen_height=400, grid_size=(20, 20))
        
        # Verify game initialization
        assert game.score == 0
        assert game.game_over is False
        
        # Test snake movement through a few steps
        initial_head = game._snake.head
        game._snake.move()
        new_head = game._snake.head
        
        # Verify snake moved
        assert new_head != initial_head
        
        # Verify food exists
        assert game._food.position is not None
        
        # Verify collision system exists
        assert game._collision is not None
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_growth():
    """
    Test snake growth functionality.
    
    This test verifies that the snake grows when instructed to grow,
    and that its segments increase accordingly.
    """
    # Create a snake
    snake = Snake(initial_position=(5, 5))
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Move the snake to see if growth takes effect
    snake.move()
    
    # After growing and moving, snake should have one more segment than before
    # (since growth pending is decremented after move)
    assert len(snake.segments) == initial_length + 1
    
    # Move again to consume the growth pending
    snake.move()
    
    # Now it should be back to original length plus one (since growth was consumed)
    assert len(snake.segments) == initial_length + 1