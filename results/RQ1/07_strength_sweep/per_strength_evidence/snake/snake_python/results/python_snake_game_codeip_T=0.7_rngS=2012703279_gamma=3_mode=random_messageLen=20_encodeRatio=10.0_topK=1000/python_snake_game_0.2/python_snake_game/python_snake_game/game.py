"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, processes user input, updates game objects,
    and handles the game loop.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.initial_speed = initial_speed
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision()
        
        # Game state variables
        self.score = 0
        self.game_over = False
        self.paused = False
        
        # Setup Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                elif event.key == pygame.K_p:
                    self.paused = not self.paused
                elif event.key == pygame.K_r and self.game_over:
                    self.restart_game()
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        food consumption, and score updates.
        """
        if self.game_over or self.paused:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_snake_boundary_collision(
                self.snake, self.grid_width, self.grid_height, self.segment_size) or
            Collision.check_snake_self_collision(self.snake)):
            self.game_over = True
            return
            
        # Check if snake ate food
        if Collision.check_snake_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, score, and game over message.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                self.snake.get_rect(segment)
            )
        
        # Draw food
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            self.food.get_rect()
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Draw pause message
        if self.paused:
            pause_font = pygame.font.Font(None, 72)
            pause_text = pause_font.render("PAUSED", True, (255, 255, 255))
            pause_rect = pause_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(pause_text, pause_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * self.segment_size, 
                            self.grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        self.paused = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating game state, and rendering the display.
        """
        running = True
        
        while running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
            
            # Check if user wants to quit
            if self.game_over and not self.paused:
                # Wait a bit before checking for restart
                pygame.time.wait(1000)
                # Check if user wants to exit after game over
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                        break
        
        # Clean up
        pygame.quit()