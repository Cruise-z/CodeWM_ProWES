"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game display.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each grid segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game components
        self.snake = Snake((self.grid_width // 2 * segment_size, 
                           self.grid_height // 2 * segment_size), 
                          segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0), 
                            pygame.Rect(segment[0], segment[1], 
                                       self.segment_size, self.segment_size))
        
        # Draw the food
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        self.food.get_rect())
        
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
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2-30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2+30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake = Snake((self.grid_width // 2 * self.segment_size, 
                           self.grid_height // 2 * self.segment_size), 
                          self.segment_size)
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed (10 FPS)