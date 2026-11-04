"""
Game orchestration module for the Python Snake Game.

This module implements the Game class which manages the game lifecycle,
handles user input, updates game state, and renders the game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class handles the game loop, user input processing, game state updates,
    and rendering of game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of the grid cells in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.initial_speed = initial_speed
        
        # Initialize game components
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                         screen_height=screen_height)
        self.collision = Collision(grid_size=grid_size)
        
        # Game state variables
        self.score = 0
        self.game_over = False
        self.paused = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
        # Font for displaying score and game over message
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
                
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.grid_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.grid_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.grid_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.grid_size, 0))
                elif event.key == pygame.K_p:
                    self.paused = not self.paused
                elif event.key == pygame.K_r and self.game_over:
                    self.reset_game()

    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        
        Handles snake movement, food collection, and collision checking.
        """
        if self.paused or self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_collision(self.snake.get_segments(), 
                                          self.food.get_position()):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake.get_segments()):
            self.game_over = True
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake.head,
                                                  self.screen_width,
                                                  self.screen_height):
            self.game_over = True

    def draw_game(self) -> None:
        """
        Draw all game elements on the screen.
        
        Renders the snake, food, score, and game over message.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.grid_size, self.grid_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                  self.grid_size, self.grid_size))
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            game_over_text = self.font.render("Game Over! Press R to restart", 
                                             True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                       self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Draw pause message
        if self.paused:
            pause_text = self.font.render("PAUSED - Press P to resume", 
                                         True, (255, 255, 255))
            text_rect = pause_text.get_rect(center=(self.screen_width//2, 
                                                   self.screen_height//2 + 50))
            self.screen.blit(pause_text, text_rect)
        
        # Update the display
        pygame.display.flip()

    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears score, resets snake and food positions, and sets game state.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False
        self.paused = False

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input, updating
        game state, and rendering graphics at a consistent frame rate.
        """
        running = True
        
        while running:
            # Handle input events
            self.handle_input()
            
            # Update game state if not game over or paused
            if not self.game_over:
                self.update_game_state()
            
            # Render the game
            self.draw_game()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
            
            # Check if user wants to quit
            if self.game_over and not self.paused:
                # Wait a bit before allowing restart
                pygame.time.delay(1000)
                
            # Check if game window was closed
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # Clean up pygame resources
        pygame.quit()