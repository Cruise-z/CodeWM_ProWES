"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the Snake game by managing game components and flow.
    
    This class handles the main game loop, user input processing, game state updates,
    and rendering of the game elements.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of grid cells for positioning
            initial_speed: Initial game speed (frames per second)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.initial_speed = initial_speed
        
        # Game components
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width, 
                                  screen_height=screen_height, 
                                  grid_size=grid_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.paused = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for snake direction changes and game control.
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
                    self.reset_game()
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.paused or self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for boundary collisions
        if self.collision.check_boundary_collision(self.snake.head):
            self.game_over = True
            return
            
        # Check for self collisions
        if self.collision.check_self_collision(self.snake.head, 
                                              self.snake.get_positions()):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_food_collision(self.snake.head, 
                                              self.food.get_position()):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, score, and game over message if applicable.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.get_positions():
            pygame.draw.rect(self.screen, (0, 255, 0), 
                            (segment[0], segment[1], self.grid_size, self.grid_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        (food_pos[0], food_pos[1], self.grid_size, self.grid_size))
        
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
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                            self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, 
                                                        self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Draw pause message
        if self.paused:
            pause_font = pygame.font.Font(None, 72)
            pause_text = pause_font.render("PAUSED", True, (255, 255, 255))
            pause_rect = pause_text.get_rect(center=(self.screen_width//2, 
                                                    self.screen_height//2))
            self.screen.blit(pause_text, pause_rect)
        
        # Update display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the score, resets the snake position, generates new food, and
        resets game state flags.
        """
        self.snake.reset()
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        self.paused = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Continues until the game is explicitly quit or closed.
        """
        running = True
        while running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render the display
            self.render()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
            
            # Exit condition
            if self.game_over and not self.paused:
                # Wait for a moment before exiting
                pygame.time.delay(1000)
                running = False
        
        # Clean up pygame resources
        pygame.quit()