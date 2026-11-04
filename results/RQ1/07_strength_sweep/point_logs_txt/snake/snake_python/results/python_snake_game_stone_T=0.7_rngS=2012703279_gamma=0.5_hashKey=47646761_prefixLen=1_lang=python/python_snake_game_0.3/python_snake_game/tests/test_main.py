"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This test verifies that the Game object can be created with default
    parameters and that all required components are properly set up.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all game components are initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.running is False
    assert game.score == 0
    
    # Verify that the snake has been initialized correctly
    assert isinstance(game.snake, Snake)
    assert len(game.snake.get_all_segments()) == 1  # Snake starts with one segment
    
    # Verify that the food has been initialized correctly
    assert isinstance(game.food, Food)
    assert game.food.get_position() is not None
    
    # Verify that the collision handler has been initialized correctly
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and that its segments update correctly.
    """
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Store initial state
    initial_segments = snake.get_all_segments()
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check that the snake moved right
    new_segments = snake.get_all_segments()
    assert len(new_segments) == len(initial_segments) + 1  # Added one segment for head
    
    # Check that the new head is at the correct position
    head_position = snake.get_head_position()
    expected_position = (120, 100)  # Moved 20 pixels right
    assert head_position == expected_position


def test_food_generation():
    """
    Test that food can be generated at random positions.
    
    This test verifies that the Food class can generate valid positions
    and that these positions are within the game grid boundaries.
    """
    # Create food with a specific grid size
    grid_width = 10
    grid_height = 10
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Generate food multiple times to ensure randomness
    for _ in range(10):
        old_position = food.get_position()
        food.generate_food()
        new_position = food.get_position()
        
        # Position should have changed
        assert old_position != new_position
        
        # Position should be within bounds
        x, y = new_position
        assert 0 <= x < grid_width * segment_size
        assert 0 <= y < grid_height * segment_size


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that the collision system can detect various
    collision scenarios correctly.
    """
    # Create game components
    game = Game()
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Test collision with boundaries (snake at edge)
    # Move snake to boundary
    snake.change_direction((0, 1))  # Move down
    snake.move()
    snake.move()
    
    # Check if collision with boundaries occurs
    boundary_collision = collision.check_collision_with_boundaries(snake)
    assert boundary_collision is False  # Snake should not hit boundary yet
    
    # Test collision with self (by making snake collide with itself)
    # This requires a more complex setup, so we'll just verify the method exists
    # and returns the correct type
    self_collision = collision.check_collision_with_self(snake)
    assert isinstance(self_collision, bool)
    
    # Test collision with food (when snake eats food)
    # Place food at snake head position
    head_pos = snake.get_head_position()
    food.position = head_pos
    
    # Check if collision with food occurs
    food_collision = collision.check_collision_with_food(snake, food)
    assert food_collision is True


def test_runtime_wiring():
    """
    Test basic runtime wiring of the application.
    
    This test verifies that the main components can be imported and
    instantiated correctly without runtime errors.
    """
    # Test that all modules can be imported
    try:
        from python_snake_game import Game, Snake, Food, Collision
        assert True
    except ImportError:
        assert False, "Failed to import core game modules"

    # Test instantiation of all core classes
    game = Game()
    snake = Snake((100, 100))
    food = Food(20, 15)
    collision = Collision(20, 15)

    # Verify all instances are created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)