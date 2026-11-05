"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game loop, input handling, and coordination
    between the snake, food, and collision systems.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_size: The dimensions of the game screen (width, height)
            segment_size: The width and height of each game element
        """
        self.screen_width, self.screen_height = screen_size
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_size=(screen_size[0] // segment_size, 
                                   screen_size[1] // segment_size),
                         segment_size=segment_size)
        self.collision = Collision(screen_size=screen_size,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode(screen_size)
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
        
        This method handles snake movement, collision checking,
        and food consumption logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_wall_collision(self.snake) or
            self.collision.check_self_collision(self.snake)):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_rect())
        
        # Draw snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], 
                              self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Update display
        pygame.display.flip()
        
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        pygame.quit()