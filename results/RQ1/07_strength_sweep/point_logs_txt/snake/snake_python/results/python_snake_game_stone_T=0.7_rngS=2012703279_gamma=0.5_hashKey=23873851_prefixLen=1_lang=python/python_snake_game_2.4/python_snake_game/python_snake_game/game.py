"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, List
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the game loop.
    """
    
    def __init__(self, window_width: int = 800, window_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid cell in pixels
        """
        # Initialize pygame
        pygame.init()
        
        # Store game configuration
        self.window_width = window_width
        self.window_height = window_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Create game window
        self.screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=grid_width, grid_height=grid_height,
                         segment_size=segment_size)
        self.collision = Collision(grid_width=grid_width, grid_height=grid_height,
                                   segment_size=segment_size)
        
        # Game state variables
        self.clock = pygame.time.Clock()
        self.score = 0
        self.game_over = False
        self.running = True
        
    def handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to control snake direction and handle quit events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs to change snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
                # Handle spacebar to restart game after game over
                elif event.key == pygame.K_SPACE and self.game_over:
                    self.restart_game()
                    
    def update(self) -> None:
        """
        Update game state.
        
        Updates snake position, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_segments = self.snake.get_segments()
        food_position = self.food.get_position()
        
        # Check if snake ate food
        if self.collision.check_food_collision(snake_segments, food_position):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(
                snake_segments, self.window_width, self.window_height):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            
    def draw(self) -> None:
        """
        Draw all game elements on the screen.
        
        Renders the snake, food, score, and game over message.
        """
        # Fill background
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0), 
                            pygame.Rect(segment[0], segment[1], 
                                      self.segment_size, self.segment_size))
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        pygame.Rect(food_pos[0], food_pos[1], 
                                  self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.window_width//2, 
                                                           self.window_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.window_width//2, 
                                                       self.window_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Update display
        pygame.display.flip()
        
    def restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        self.snake = Snake(segment_size=self.segment_size)
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        try:
            # Main game loop
            while self.running:
                self.handle_events()
                self.update()
                self.draw()
                
                # Control game speed
                self.clock.tick(10)  # 10 FPS
                
            # Clean up
            pygame.quit()
            return "success"
            
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            pygame.quit()
            return "error"