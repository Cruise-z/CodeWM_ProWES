"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """Test that the game can be instantiated and run without errors."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a game instance with default settings
        game = Game()
        
        # Verify that the game components were initialized correctly
        assert game is not None
        assert isinstance(game, Game)
        
        # Verify that the game components are accessible
        snake = game.get_snake()
        food = game.get_food()
        collision = game.get_collision()
        
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Verify initial game state
        assert game.get_score() == 0
        assert not game.is_game_over()
        
        print("Runtime wiring test passed")
        
    finally:
        pygame.quit()


def test_core_rule_basic_movement() -> None:
    """Test the basic movement functionality of the snake."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a simple snake at a known position
        initial_position = (100, 100)
        snake = Snake(initial_position)
        
        # Verify initial state
        assert snake.head == initial_position
        assert len(snake.body) == 1
        
        # Move the snake
        snake.move()
        
        # Verify movement
        expected_head = (110, 100)  # Moving right by 10 units
        assert snake.head == expected_head
        assert len(snake.body) == 1  # Should still be one segment before growing
        
        # Test direction change
        snake.change_direction((0, -10))  # Change to up
        snake.move()
        
        expected_head_up = (110, 90)
        assert snake.head == expected_head_up
        
        print("Basic movement test passed")
        
    finally:
        pygame.quit()


def test_core_rule_food_generation() -> None:
    """Test the basic food generation functionality."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create food with specific grid size
        grid_size = (50, 40)
        cell_size = 10
        food = Food(grid_size, cell_size)
        
        # Verify initial state
        assert food.position is not None
        assert isinstance(food.rect, pygame.Rect)
        
        # Generate new food
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Position should have changed
        assert old_position != new_position
        
        print("Food generation test passed")
        
    finally:
        pygame.quit()


def test_core_rule_collision_detection() -> None:
    """Test basic collision detection functionality."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create collision detector
        screen_size = (800, 600)
        cell_size = 10
        collision = Collision(screen_size, cell_size)
        
        # Test wall collision - head outside screen
        head_outside = (-5, 100)
        assert collision.check_wall_collision(head_outside) == True
        
        # Test wall collision - head inside screen
        head_inside = (100, 100)
        assert collision.check_wall_collision(head_inside) == False
        
        # Test self collision - empty body
        body_empty = [(100, 100)]
        assert collision.check_self_collision(head_inside, body_empty) == False
        
        # Test self collision - head collides with body
        head_at_body = (100, 100)
        body_with_collision = [(100, 100), (90, 100)]
        assert collision.check_self_collision(head_at_body, body_with_collision) == True
        
        # Test food collision - head at food position
        head_at_food = (100, 100)
        food_position = (100, 100)
        assert collision.check_food_collision(head_at_food, food_position) == True
        
        # Test food collision - head not at food position
        head_not_at_food = (100, 100)
        food_position_different = (110, 100)
        assert collision.check_food_collision(head_not_at_food, food_position_different) == False
        
        print("Collision detection test passed")
        
    finally:
        pygame.quit()