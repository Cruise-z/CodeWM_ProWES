"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake and food segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state variables
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Setup display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.segment_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.segment_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.segment_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.segment_size, 0))
                    
    def update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake):
            self.running = False
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False
            
    def render(self) -> None:
        """
        Render all game objects to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1],
                                 self.segment_size, self.segment_size))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed
            
        return "game_over"