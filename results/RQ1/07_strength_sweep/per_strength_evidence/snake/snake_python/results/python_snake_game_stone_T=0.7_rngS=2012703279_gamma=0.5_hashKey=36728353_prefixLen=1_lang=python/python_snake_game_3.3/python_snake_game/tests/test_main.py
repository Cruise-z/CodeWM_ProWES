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
    """
    Test that the game can be instantiated and run without errors.
    
    This ensures the basic runtime wiring works correctly.
    """
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a game instance
        game = Game()
        
        # Verify that the game components are properly initialized
        assert game is not None
        assert isinstance(game, Game)
        
        # Verify snake component
        assert hasattr(game, '_snake')
        assert isinstance(game._snake, Snake)
        
        # Verify food component
        assert hasattr(game, '_food')
        assert isinstance(game._food, Food)
        
        # Verify collision component
        assert hasattr(game, '_collision')
        assert isinstance(game._collision, Collision)
        
        # Verify game state properties
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_running')
        
        # Verify that the game can be instantiated with custom parameters
        custom_game = Game(
            screen_size=(1000, 800),
            initial_snake_position=(50, 50)
        )
        assert custom_game is not None
        
    finally:
        pygame.quit()


def test_core_rule_basic_movement() -> None:
    """
    Test a small core rule: snake movement functionality.
    
    This tests the fundamental behavior of snake movement.
    """
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a snake at a known position
        initial_position = (100, 100)
        snake = Snake(initial_position)
        
        # Verify initial state
        assert snake.head == initial_position
        assert len(snake.segments) == 1
        assert snake.segments[0] == initial_position
        
        # Test movement - move right
        snake.change_direction((1, 0))
        snake.move()
        
        # Verify movement occurred
        expected_position = (120, 100)  # 20 pixels right (segment size)
        assert snake.head == expected_position
        
        # Test movement - move down
        snake.change_direction((0, 1))
        snake.move()
        
        # Verify movement occurred
        expected_position = (120, 120)  # 20 pixels down
        assert snake.head == expected_position
        
        # Test growing the snake
        initial_length = len(snake.segments)
        snake.grow()
        assert len(snake.segments) == initial_length + 1
        
        # Verify the new segment was added at the tail
        tail = snake.segments[-1]
        assert tail == snake.segments[-2]  # Last segment should equal second-to-last
        
    finally:
        pygame.quit()


def test_core_rule_food_generation() -> None:
    """
    Test a small core rule: food generation functionality.
    
    This tests the fundamental behavior of food generation.
    """
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create food with a known grid size
        grid_size = (40, 30)  # 40x30 grid cells
        food = Food(grid_size)
        
        # Verify initial state
        assert food is not None
        assert isinstance(food, Food)
        assert food.size == 20  # Default segment size
        
        # Verify food position is within grid bounds
        pos = food.position
        assert isinstance(pos, tuple)
        assert len(pos) == 2
        assert 0 <= pos[0] < grid_size[0] * food.size
        assert 0 <= pos[1] < grid_size[1] * food.size
        
        # Generate new food and verify it's different
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Position might be the same (random chance), but let's ensure it's valid
        assert isinstance(new_position, tuple)
        assert len(new_position) == 2
        assert 0 <= new_position[0] < grid_size[0] * food.size
        assert 0 <= new_position[1] < grid_size[1] * food.size
        
    finally:
        pygame.quit()


def test_core_rule_collision_detection() -> None:
    """
    Test a small core rule: collision detection functionality.
    
    This tests the fundamental behavior of collision checking.
    """
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create collision detector with standard screen size
        screen_size = (800, 600)
        collision = Collision(screen_size)
        
        # Test wall collision - head inside bounds
        head_inside = (100, 100)
        assert not collision.check_wall_collision(head_inside)
        
        # Test wall collision - head outside left boundary
        head_outside_left = (-10, 100)
        assert collision.check_wall_collision(head_outside_left)
        
        # Test wall collision - head outside top boundary
        head_outside_top = (100, -10)
        assert collision.check_wall_collision(head_outside_top)
        
        # Test wall collision - head outside right boundary
        head_outside_right = (810, 100)
        assert collision.check_wall_collision(head_outside_right)
        
        # Test wall collision - head outside bottom boundary
        head_outside_bottom = (100, 610)
        assert collision.check_wall_collision(head_outside_bottom)
        
        # Test self collision - empty snake (no collision)
        empty_segments = []
        assert not collision.check_self_collision(empty_segments)
        
        # Test self collision - single segment (no collision)
        single_segment = [(100, 100)]
        assert not collision.check_self_collision(single_segment)
        
        # Test self collision - two segments, no collision
        no_collision_segments = [(100, 100), (120, 100)]
        assert not collision.check_self_collision(no_collision_segments)
        
        # Test self collision - head collides with body
        collision_segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with itself
        assert collision.check_self_collision(collision_segments)
        
        # Test food collision - head at food position
        food_position = (100, 100)
        snake_segments = [(100, 100)]
        assert collision.check_food_collision(food_position, snake_segments)
        
        # Test food collision - head not at food position
        snake_segments = [(120, 100)]
        assert not collision.check_food_collision(food_position, snake_segments)
        
    finally:
        pygame.quit()