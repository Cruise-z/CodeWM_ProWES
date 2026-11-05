"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game lifecycle,
including handling user input, updating game state, and rendering the game.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 20,
                 grid_height: int = 15,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the Game with its parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of grid cells horizontally
            grid_height: Number of grid cells vertically
            segment_size: Size of each grid cell in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Grid setup
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Game state
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        self.speed = initial_speed
        self.score = 0
        self.running = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Sets up the Pygame window and handles the game loop including
        event processing, game updates, and rendering.
        
        Returns:
            A string describing the game outcome ("quit", "game_over")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Set up font for score display
        font = pygame.font.Font(None, 36)
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                        
            # Update game state
            self.update_game_state()
            
            # Render everything
            self.render(screen, font)
            
            # Control the game speed
            clock.tick(self.speed)
            
        # Clean up
        pygame.quit()
        return "game_over"
        
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_result = self.collision.check_collision(self.snake, self.food)
        
        if collision_result == "food":
            # Snake ate the food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
        elif collision_result == "wall" or collision_result == "self":
            # Game over conditions
            self.running = False
            
    def render(self, screen: pygame.Surface, font: pygame.font.Font) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The Pygame surface to draw on
            font: The font to use for text rendering
        """
        # Clear the screen
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw the score
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()