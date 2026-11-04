"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game screen.
    """
    
    def __init__(self, width: int = 800, height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            width: The width of the game window in pixels
            height: The height of the game window in pixels
            initial_snake_position: The starting position of the snake
        """
        self.width = width
        self.height = height
        self.snake = Snake(initial_snake_position)
        self.food = Food()
        self.collision = Collision()
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((width, height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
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
                    # Restart game on spacebar when game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        
        This method handles the core game logic including:
        - Moving the snake
        - Checking for collisions
        - Handling food consumption
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food((self.width, self.height))
            self.score += 10
            
        # Check boundary collision
        if self.collision.check_boundary_collision(self.snake, (self.width, self.height)):
            self.game_over = True
            
        # Check self collision
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
    
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_rect())
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self.snake.segment_size, self.snake.segment_size))
        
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
            game_over_rect = game_over_text.get_rect(center=(self.width//2, self.height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.width//2, self.height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the score, resets the snake position, and generates new food.
        """
        self.snake = Snake((400, 300))
        self.food.generate_food((self.width, self.height))
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating state, and rendering graphics until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS