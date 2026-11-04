"""
Game orchestration module for the Snake Game.

This module implements the main game loop and coordinates
the interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game lifecycle, including initialization,
    updating game state, rendering, and handling user input.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
            fps: The frame rate for the game loop
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Sets up the Pygame window, handles events, updates game state,
        and renders the game.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Initial food generation
        self.food.generate_food(self.snake.segments)
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self._update_state()
            
            # Render everything
            self._render(screen)
            
            # Control frame rate
            clock.tick(self.fps)
        
        # Clean up
        pygame.quit()
        return "quit" if not self.running else "game_over"
    
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Get positions for collision checks
        head_pos = self.snake.get_head_position()
        body_pos = self.snake.get_body_positions()
        food_pos = self.food.get_position()
        
        # Check for collisions
        if (self.collision.check_wall_collision(head_pos) or
            self.collision.check_snake_collision(head_pos, body_pos)):
            self.running = False
            return
        
        # Check if snake ate food
        if self.collision.check_food_collision(head_pos, food_pos):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food
            self.food.mark_eaten()
            self.food.generate_food(self.snake.segments)
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.segments:
            pygame.draw.rect(screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
        
        # Draw the food
        if not self.food.is_eaten:
            pygame.draw.rect(screen, (255, 0, 0),
                           pygame.Rect(self.food.get_position()[0],
                                     self.food.get_position()[1],
                                     self.segment_size, self.segment_size))
        
        # Update the display
        pygame.display.flip()